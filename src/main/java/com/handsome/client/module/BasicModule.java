package com.handsome.client.module;
import com.handsome.client.setting.*; import com.handsome.client.render.Theme;
public final class BasicModule extends Module {
 public BasicModule(String name, Category category, String description){ super(name,category,description); seed(name); }
 private void seed(String n){
  add(new KeybindSetting("Keybind",0));
  if(n.equals("KillAura")){add(new NumberSetting("Range",3.2,2.5,6,0.1));add(new NumberSetting("CPS",10,1,20,1));add(new ModeSetting("Rotations","Legit","Legit","Silent","Blatant"));add(new ModeSetting("Target","Distance","Distance","Health","Angle"));}
  else if(n.equals("Velocity")){add(new NumberSetting("Horizontal",0,0,100,1));add(new NumberSetting("Vertical",0,0,100,1));}
  else if(n.equals("Fly")||n.equals("Speed")||n.equals("LongJump")){add(new ModeSetting("Mode","Vanilla","Vanilla","Hypixel","Blatant"));add(new NumberSetting("Speed",1,0.1,5,0.1));}
  else if(n.contains("ESP")||n.equals("Nametags")){add(new BooleanSetting("Boxes",true));add(new BooleanSetting("Tracers",false));add(new ColorSetting("Color", Theme.PURPLE_BRIGHT));}
  else if(n.equals("Time Changer")){add(new NumberSetting("Time",18000,0,24000,500));}
  else if(n.equals("Weather Changer")){add(new ModeSetting("Weather","Clear","Clear","Rain","Thunder"));}
  else if(n.equals("Custom Crosshair")){add(new NumberSetting("Size",5,1,15,1));add(new ColorSetting("Color",Theme.PURPLE_BRIGHT));}
  else { add(new BooleanSetting("Anti-cheat friendly", true)); }
 }
}
