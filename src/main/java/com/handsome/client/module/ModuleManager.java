package com.handsome.client.module;
import java.util.*;
public final class ModuleManager {
 private final List<Module> modules=new ArrayList<Module>(); private final Map<String,List<String>> profiles=new LinkedHashMap<String,List<String>>();
 public void bootstrap(){ if(!modules.isEmpty())return;
  add("KillAura",Category.COMBAT,"Attacks nearby opponents with range, CPS, rotations and targeting settings."); add("AutoBlock",Category.COMBAT,"1.8 sword block helper with safe timing modes."); add("Criticals",Category.COMBAT,"Attempts critical hit timing."); add("Reach",Category.COMBAT,"Reach display and light client-side interaction tuning."); add("Velocity",Category.COMBAT,"Configurable knockback reduction."); add("AutoSoup",Category.COMBAT,"Uses soup/potions from the hotbar."); add("AutoPot",Category.COMBAT,"Throws healing potions when low."); add("AimAssist",Category.COMBAT,"Legit aim assistance with smoothing."); add("Hitbox Visuals",Category.COMBAT,"Renders purple target hitbox overlays.");
  add("Sprint",Category.MOVEMENT,"Keeps sprint active."); add("Fly",Category.MOVEMENT,"Creative-like flight modes for private/testing worlds."); add("Speed",Category.MOVEMENT,"Movement speed modes."); add("NoSlow",Category.MOVEMENT,"Reduces item-use slowdown."); add("LongJump",Category.MOVEMENT,"Configurable jump boost modes.");
  for(String n: new String[]{"Custom Crosshair","ArmorHUD","PotionHUD","Keystrokes","Reach Display","Coordinates","FPS Display","Ping Display","Fullbright","NoHurtCam","ItemESP","PlayerESP","Nametags","TNT Timer","Damage Indicators","Hit Particles"}) add(n,Category.RENDER,"Purple/black themed render utility.");
  for(String n: new String[]{"AutoGG","ToggleSneak","ToggleSprint","FastPlace","FastUse","NoFall"}) add(n,Category.PLAYER,"Player quality-of-life utility.");
  for(String n: new String[]{"X-Ray","ChestESP","Radar","Minimap","Freelook","Time Changer","Weather Changer"}) add(n, n.equals("AutoGG")?Category.MISC:Category.WORLD,"World and perspective utility.");
  for(String n: new String[]{"Watermark","ClickGUI","HUD Editor","Profiles","Discord RPC","Cape System","Performance Lite"}) add(n,Category.CLIENT,"Client polish and management feature.");
  profiles.put("PVP", Arrays.asList("Sprint","Keystrokes","ArmorHUD","PotionHUD","Reach Display","FPS Display","Ping Display","Watermark")); profiles.put("Skywars", Arrays.asList("Sprint","NoSlow","ChestESP","PlayerESP","Nametags")); profiles.put("Bedwars", Arrays.asList("Sprint","NoSlow","TNT Timer","ArmorHUD","AutoGG"));
 }
 private void add(String n,Category c,String d){modules.add(new BasicModule(n,c,d));}
 public List<Module> getModules(){return Collections.unmodifiableList(modules);} public List<Module> in(Category c){List<Module> r=new ArrayList<Module>(); for(Module m:modules) if(m.getCategory()==c) r.add(m); return r;} public Module byName(String n){for(Module m:modules) if(m.getName().equalsIgnoreCase(n)) return m; return null;} public Map<String,List<String>> profiles(){return profiles;}
 public void applyProfile(String name){List<String> p=profiles.get(name); if(p==null)return; for(Module m:modules)m.setEnabled(p.contains(m.getName()));}
 public void onTick(){for(Module m:modules) if(m.isEnabled()) m.onTick();} public void onRender2D(float d){for(Module m:modules) if(m.isEnabled()) m.onRender2D(d);}
}
