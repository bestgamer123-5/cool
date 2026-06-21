package com.handsome.client.module;
import com.handsome.client.setting.*; import java.util.*;
public class Module {
 private final String name, description; private final Category category; private boolean enabled; private int key; private final List<Setting<?>> settings=new ArrayList<Setting<?>>();
 public Module(String n, Category c, String d){name=n;category=c;description=d;}
 public String getName(){return name;} public Category getCategory(){return category;} public String getDescription(){return description;} public boolean isEnabled(){return enabled;} public int getKey(){return key;} public void setKey(int key){this.key=key;} public List<Setting<?>> getSettings(){return Collections.unmodifiableList(settings);} protected <T extends Setting<?>> T add(T s){settings.add(s);return s;}
 public void toggle(){setEnabled(!enabled);} public void setEnabled(boolean v){ if(enabled==v)return; enabled=v; if(v)onEnable(); else onDisable(); } protected void onEnable(){} protected void onDisable(){} public void onTick(){} public void onRender2D(float tickDelta){}
}
