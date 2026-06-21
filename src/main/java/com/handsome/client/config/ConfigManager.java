package com.handsome.client.config;
import com.handsome.client.module.*; import java.io.*; import java.util.*;
public final class ConfigManager { private final ModuleManager modules; private final File dir=new File("config/handsomeclient"); public ConfigManager(ModuleManager m){modules=m;}
 public void loadGlobal(){dir.mkdirs(); File f=new File(dir,"global.json"); if(!f.isFile()) { saveGlobal(); return; } try{String s=read(f); for(Module m:modules.getModules()) m.setEnabled(s.contains('"'+m.getName()+'"'+":true"));}catch(IOException ignored){} }
 public void saveGlobal(){dir.mkdirs(); File f=new File(dir,"global.json"); try(PrintWriter w=new PrintWriter(new FileWriter(f))){w.println("{\n  \"profile\": \"global\","); int i=0; for(Module m:modules.getModules()) w.println("  \""+m.getName()+"\":"+m.isEnabled()+(++i<modules.getModules().size()?',':' ')); w.println("}");}catch(IOException ignored){} }
 private static String read(File f)throws IOException{BufferedReader br=new BufferedReader(new FileReader(f)); StringBuilder sb=new StringBuilder(); String l; while((l=br.readLine())!=null)sb.append(l); br.close(); return sb.toString();}
}
