package com.handsome.client.setting;
public abstract class Setting<T> { private final String name; private T value; protected Setting(String n,T v){name=n;value=v;} public String getName(){return name;} public T get(){return value;} public void set(T v){value=v;} }
