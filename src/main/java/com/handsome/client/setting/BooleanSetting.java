package com.handsome.client.setting; public final class BooleanSetting extends Setting<Boolean>{ public BooleanSetting(String n, boolean v){super(n,v);} public void toggle(){set(!get());}}
