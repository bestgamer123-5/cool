package com.handsome.client.gui;
import com.handsome.client.config.ConfigManager; import com.handsome.client.module.*; import com.handsome.client.render.Theme; import java.util.*;
/** Lightweight panel-model ClickGUI. Rendering hooks are supplied by mixins in-game; this model stores layout, drag, search and toggle state. */
public final class ClickGuiScreen { private final ModuleManager modules; private final ConfigManager configs; private String search=""; private final Map<Category,Panel> panels=new EnumMap<Category,Panel>(Category.class);
 public ClickGuiScreen(ModuleManager m, ConfigManager c){modules=m;configs=c; int x=18; for(Category cat:Category.values()){panels.put(cat,new Panel(cat,x,28)); x+=118;}}
 public Map<Category,Panel> panels(){return panels;} public void setSearch(String s){search=s==null?"":s.toLowerCase(Locale.ROOT);} public List<Module> visible(Category c){List<Module> out=new ArrayList<Module>(); for(Module m:modules.in(c)) if(search.isEmpty()||m.getName().toLowerCase(Locale.ROOT).contains(search)) out.add(m); return out;} public void save(){configs.saveGlobal();}
 public static final class Panel { public final Category category; public int x,y,width=108; public boolean open=true, dragging; public float animation; Panel(Category c,int x,int y){category=c;this.x=x;this.y=y;} public int headerColor(){return Theme.PURPLE;} }
}
