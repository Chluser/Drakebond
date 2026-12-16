package ru.drakebond;

import static ru.drakebond.L10n.tr;

import com.github.kay9.dragonmounts.dragon.TameableDragon;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.*;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.*;
import net.minecraftforge.fml.common.Mod;
import org.joml.*;
import java.lang.Math;
import static ru.drakebond.Art.*;

@Mod.EventBusSubscriber(modid=Drakebond.ID,value=Dist.CLIENT)
public final class Rider {
    static final ResourceLocation ICONS=ResourceLocation.fromNamespaceAndPath(Drakebond.ID,"textures/gui/arts.png");
    private static final ResourceLocation CARGO_ICON=ResourceLocation.fromNamespaceAndPath(Drakebond.ID,"textures/gui/cargo.png");
    private static Sigils.Bar current;
    private static int elapsed;
    private static LivingEntity marked;
    private static double fov;
    private static boolean lmb,rmb;
    static void book(Sigils.Book book){
        if(Minecraft.getInstance().screen instanceof BondScreen menu&&menu.v.id().equals(book.id()))menu.abilities(book);
    }
    static void bar(Sigils.Bar state){current=state;elapsed=0;}
    @SubscribeEvent public static void leave(ClientPlayerNetworkEvent.LoggingOut e){
        current=null;marked=null;lmb=rmb=false;Aura.clear();
        // DML 1.2.3's controls hint can otherwise tick after the local player has been cleared.
        var p=Minecraft.getInstance().player;
        if(p!=null){
            if(p.getVehicle() instanceof TameableDragon)p.stopRiding();
            com.github.kay9.dragonmounts.client.MountControlsMessenger.tick();
        }
    }
    static TameableDragon riding(Minecraft mc){
        return mc.player!=null&&mc.player.getVehicle() instanceof TameableDragon d && d.isTamedFor(mc.player)
            && current!=null && current.id()==d.getId() && elapsed<60 ? d:null;
    }
    @SubscribeEvent public static void tick(TickEvent.ClientTickEvent e){
        if(e.phase!=TickEvent.Phase.END)return;
        var mc=Minecraft.getInstance();
        if(mc.level==null||mc.player==null){current=null;marked=null;return;}
        if(!mc.isPaused()){Aura.tick(mc.level); if(elapsed<100)elapsed++;}
        if(!mc.options.keyAttack.isDown())lmb=false;
        if(!mc.options.keyUse.isDown())rmb=false;
        var d=riding(mc);
        int rank=current==null?0:current.first()==ARC?current.r1():current.second()==ARC?current.r2():0;
        if(d==null||rank==0||mc.screen!=null){marked=null;return;}
        if(mc.player.tickCount%2==0){
            marked=Targeting.pick(d,mc.player,rank,current.pvp(),current.friends());
        }
    }
    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void input(InputEvent.InteractionKeyMappingTriggered e){
        if(!e.isAttack()&&!e.isUseItem())return;
        var mc=Minecraft.getInstance();var d=riding(mc);
        if(d==null||mc.screen!=null||mc.player.isSpectator())return;
        boolean one=e.isAttack();int i=one?current.first():current.second();
        if(i<0 || (one?current.r1():current.r2())<2)return;
        e.setCanceled(true);e.setSwingHand(false);
        if(e.getHand()!=InteractionHand.MAIN_HAND || (one?lmb:rmb))return;
        if(one)lmb=true;else rmb=true;
        Net.CH.sendToServer(new Sigils.Action(d.getUUID(),Sigils.CAST,one?0:1,0,0));
    }
    @SubscribeEvent public static void camera(ViewportEvent.ComputeFov e){
        if(e.usedConfiguredFov())fov=e.getFOV();
    }
    static void icon(GuiGraphics g,int i,int x,int y,int size){
        if(i<0||i>=N)return;
        RenderSystem.enableBlend();
        if(i==CARGO)g.blit(CARGO_ICON,x,y,size,size,0f,0f,24,24,24,24);
        else g.blit(ICONS,x,y,size,size,i*24f,0f,24,24,144,24);
        RenderSystem.disableBlend();
    }
    @SubscribeEvent public static void hud(RenderGuiEvent.Post event){
        var mc=Minecraft.getInstance();var d=riding(mc);
        if(d==null||mc.options.hideGui||mc.screen!=null)return;
        var g=event.getGuiGraphics();
        if(marked!=null && marked.isAlive() && !marked.isInvisible() && !marked.isInvisibleTo(mc.player))
            marker(mc,d,g);
        int y=Math.max(8,g.guiHeight()-124);
        for(int s=0;s<2;s++){
            int idx=s==0?current.first():current.second();if(idx<0||idx>=N)continue;
            int rank=s==0?current.r1():current.r2();
            int left=Math.max(0,(s==0?current.left1():current.left2())-elapsed);
            int color=left>0||rank==1?0xffafb8ca:TINT[idx];
            int x=5,yy=y+s*24;
            String name=tr(TITLE[idx]);
            int w=Math.max(86,mc.font.width(name)+28);
            g.fill(x,yy,x+w,yy+22,0xd507101e);
            g.fill(x,yy,x+2,yy+22,color);
            icon(g,idx,x+4,yy+2,18);
            g.drawString(mc.font,name,x+24,yy+2,color,false);
            String key=s==0?tr("drakebond.key.primary"):tr("drakebond.key.secondary");
            String detail=rank==1?tr("drakebond.key.need_rank"):left>0?(left+19)/20+tr("drakebond.unit.seconds"):ROMAN[rank];
            g.drawString(mc.font,key+" · "+detail,x+24,yy+12,0xffedf5ff,false);
        }
    }
    private static void marker(Minecraft mc,TameableDragon d,GuiGraphics g){
        var cam=mc.gameRenderer.getMainCamera();
        Vec3 mid=marked.getBoundingBox().getCenter();
        if(!Targeting.visible(d,marked,mc.player)||!Targeting.clear(d,cam.getPosition(),mid))return;
        Vec3 delta=mid.subtract(cam.getPosition());
        var local=new Vector3f((float)delta.x,(float)delta.y,(float)delta.z).rotate(new Quaternionf(cam.rotation()).conjugate());
        if(local.z<=.05)return;
        int w=g.guiWidth(),h=g.guiHeight();
        double focal=h*.5/Math.tan(Math.toRadians(fov>1?fov:mc.options.fov().get())*.5);
        double scale=focal/local.z;
        int x=(int)Math.round(w*.5-local.x*scale),y=(int)Math.round(h*.5-local.y*scale);
        if(x<0||x>w||y<0||y>h)return;
        int dx=Math.max(8,Math.min(w/4,(int)(marked.getBbWidth()*.6*scale+4)));
        int dy=Math.max(9,Math.min(h/3,(int)(marked.getBbHeight()*.55*scale+3)));
        int c=mc.player.tickCount%18<9?0xffedbaff:0xffc595ff;
        for(int a:new int[]{-1,1})for(int b:new int[]{-1,1}){
            int xx=x+a*dx,yy=y+b*dy;
            g.fill(xx,yy,xx-5*a,yy-2*b,c);
            g.fill(xx,yy,xx-2*a,yy-5*b,c);
        }
        String text=mc.font.plainSubstrByWidth(marked.getName().getString(),Math.min(w/2,125));
        int tx=Math.max(3,Math.min(w-mc.font.width(text)-3,x-mc.font.width(text)/2));
        int ty=Math.max(3,y-dy-12);
        g.fill(tx-2,ty-1,tx+mc.font.width(text)+2,ty+9,0xc527163d);
        g.drawString(mc.font,text,tx,ty,0xffffdaff,false);
    }
}
