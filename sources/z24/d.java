package z24;

import bv4.n0;
import com.tencent.mm.modelvoice.MediaRecorder;
import dw0.j;
import dw0.x;
import ht.o0;
import jt.c1;
import sn0.g0;
import wq4.tn6;

/* loaded from: classes7.dex */
public abstract class d {
    public static tn6 a(int i16, String str, long j16, String str2) {
        int iSilkGetEncSampleRate;
        tn6 tn6Var = new tn6();
        if (i16 == 0) {
            tn6Var.f410892f = 8000;
            tn6Var.f410893g = 16;
            tn6Var.f410890d = 5;
            tn6Var.f410891e = 5;
        } else if (i16 == 1) {
            tn6Var.f410892f = 16000;
            tn6Var.f410893g = 16;
            tn6Var.f410890d = 4;
            tn6Var.f410891e = 4;
        } else if (i16 != 4) {
            tn6Var.f410892f = 0;
            tn6Var.f410893g = 0;
            tn6Var.f410890d = 0;
            tn6Var.f410891e = 0;
        } else {
            tn6Var.f410892f = 16000;
            j jVarFa = null;
            try {
                jVarFa = ((o0) ((c1) n0.c(c1.class))).fa(g0.S1(str2, j16), str);
                if ((jVarFa instanceof x) && (iSilkGetEncSampleRate = MediaRecorder.SilkGetEncSampleRate(((x) jVarFa).d(0, 1).f216719a, 0L)) >= 8000) {
                    tn6Var.f410892f = iSilkGetEncSampleRate;
                }
            } catch (Throwable unused) {
                if (jVarFa != null) {
                }
            }
            try {
                jVarFa.b();
            } catch (Throwable unused2) {
            }
            tn6Var.f410893g = 16;
            tn6Var.f410890d = 6;
            tn6Var.f410891e = 6;
        }
        return tn6Var;
    }
}
