package yt0;

import com.tencent.mm.sdk.platformtools.m2;
import dl.d0;
import dl.f0;

/* loaded from: classes8.dex */
public abstract class c {
    public static String a(String str, String str2) {
        m2.j("MicroMsg.AudioPlayerHelper", "createAudioPlayer, appId:%s, audioId:%s", str, str2);
        f0 f0Var = new f0();
        d0 d0Var = f0Var.f212764a;
        d0Var.f212527a = 10;
        d0Var.f212529c = str;
        d0Var.f212528b = str2;
        v93.c.a(f0Var);
        return d0Var.f212528b;
    }

    public static boolean b(String str) {
        m2.j("MicroMsg.AudioPlayerHelper", "destroyAudio, audioId:%s", str);
        f0 f0Var = new f0();
        d0 d0Var = f0Var.f212764a;
        d0Var.f212527a = 5;
        d0Var.f212528b = str;
        v93.c.a(f0Var);
        return f0Var.f212765b.f212667a;
    }

    public static b c(String str) {
        f0 f0Var = new f0();
        d0 d0Var = f0Var.f212764a;
        d0Var.f212527a = 16;
        d0Var.f212528b = str;
        v93.c.a(f0Var);
        return d0Var.f212531e;
    }

    public static d d(String str) {
        f0 f0Var = new f0();
        d0 d0Var = f0Var.f212764a;
        d0Var.f212527a = 6;
        d0Var.f212528b = str;
        v93.c.a(f0Var);
        return f0Var.f212765b.f212668b;
    }

    public static boolean e(String str) {
        f0 f0Var = new f0();
        d0 d0Var = f0Var.f212764a;
        d0Var.f212527a = 2;
        d0Var.f212528b = str;
        v93.c.a(f0Var);
        return f0Var.f212765b.f212667a;
    }

    public static boolean f(String str, int i16) {
        m2.j("MicroMsg.AudioPlayerHelper", "seekToAudio, audioId:%s, currentTime:%d", str, Integer.valueOf(i16));
        f0 f0Var = new f0();
        d0 d0Var = f0Var.f212764a;
        d0Var.f212527a = 4;
        d0Var.f212528b = str;
        d0Var.f212530d = i16;
        v93.c.a(f0Var);
        return f0Var.f212765b.f212667a;
    }

    public static boolean g(b bVar) {
        String str = bVar.f439313a;
        f0 f0Var = new f0();
        d0 d0Var = f0Var.f212764a;
        d0Var.f212527a = 0;
        d0Var.f212528b = bVar.f439313a;
        d0Var.f212531e = bVar;
        v93.c.a(f0Var);
        return f0Var.f212765b.f212667a;
    }

    public static boolean h(String str) {
        m2.j("MicroMsg.AudioPlayerHelper", "stopAudio, audioId:%s", str);
        f0 f0Var = new f0();
        d0 d0Var = f0Var.f212764a;
        d0Var.f212527a = 3;
        d0Var.f212528b = str;
        v93.c.a(f0Var);
        return f0Var.f212765b.f212667a;
    }
}
