package com.csg.auth.utils;

public class Sm4Context {
    public int mode = 1;
    public long[] sk = new long[32];
    public boolean isPadding = true;

    public Sm4Context() {
    }
}
