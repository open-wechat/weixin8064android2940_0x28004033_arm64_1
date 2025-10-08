package yo3;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import xc3.q;

/* loaded from: classes11.dex */
public enum l implements k {
    INSTANCE;

    @Override // yo3.k
    public void Ac() {
        ((k) n0.c(k.class)).Ac();
    }

    @Override // yo3.k
    public void K9(String str) {
        try {
            ((k) n0.c(k.class)).K9(str);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporter", "call rpouissi failed :" + th6, null);
        }
    }

    @Override // yo3.k
    public void Oa(int i16, String str, boolean z16) {
        try {
            ((k) n0.c(k.class)).Oa(i16, str, z16);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporter", "call rci failed: " + th6, null);
        }
    }

    @Override // yo3.k
    public void Oc(String str, byte[] bArr) {
        ((k) n0.c(k.class)).Oc(str, bArr);
    }

    @Override // yo3.k
    public void S9(int i16, int i17, boolean z16) {
        ((k) n0.c(k.class)).S9(i16, i17, z16);
    }

    @Override // yo3.k
    public void T2(int i16, ArrayList arrayList, int i17) {
        ((k) n0.c(k.class)).T2(i16, arrayList, i17);
    }

    @Override // yo3.k
    public void Tb(String str, byte[] bArr) {
        ((k) n0.c(k.class)).Tb(str, bArr);
    }

    @Override // yo3.k
    public void Tc(byte[] bArr) {
        ((k) n0.c(k.class)).Tc(bArr);
    }

    @Override // yo3.k
    public void U6(byte[] bArr) {
        ((k) n0.c(k.class)).U6(bArr);
    }

    @Override // yo3.k
    public void We(int i16) {
        ((k) n0.c(k.class)).We(i16);
    }

    @Override // yo3.k
    public void Xa(Intent intent) {
        ((k) n0.c(k.class)).Xa(intent);
    }

    @Override // yo3.k
    public void Xc(String str) {
        ((k) n0.c(k.class)).Xc(str);
    }

    @Override // yo3.k
    public void Z6(int i16, AudioModeStatus audioModeStatus) {
        ((k) n0.c(k.class)).Z6(i16, audioModeStatus);
    }

    @Override // yo3.k
    public void Za(String str, long j16, String str2, int i16) {
        ((k) n0.c(k.class)).Za(str, j16, str2, i16);
    }

    @Override // yo3.k
    public void Zf(int i16, int i17) {
        ((k) n0.c(k.class)).Zf(i16, i17);
    }

    @Override // yo3.k
    public void a(int i16, String str, long j16, int i17, String str2) {
        ((k) n0.c(k.class)).a(i16, str, j16, i17, str2);
    }

    public void b(int i16) {
        ((k) n0.c(k.class)).Zf(i16, 0);
    }

    @Override // yo3.k
    public boolean b5(int i16, long j16) {
        return ((k) n0.c(k.class)).b5(i16, j16);
    }

    @Override // yo3.k
    public void b9(int i16) {
        ((k) n0.c(k.class)).b9(i16);
    }

    @Override // yo3.k
    public void bh() {
        ((k) n0.c(k.class)).bh();
    }

    @Override // yo3.k
    public void id(Intent intent, String str) {
        ((k) n0.c(k.class)).id(intent, str);
    }

    @Override // yo3.k
    public void l2(byte[] bArr) {
        ((k) n0.c(k.class)).l2(bArr);
    }

    @Override // yo3.k
    public void l3() {
        ((k) n0.c(k.class)).l3();
    }

    @Override // yo3.k
    public void m6(int i16, String str, q qVar) {
        try {
            ((k) n0.c(k.class)).m6(i16, str, qVar);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporter", "call rci failed: " + th6, null);
        }
    }

    @Override // yo3.k
    public void me(int i16) {
        ((k) n0.c(k.class)).me(i16);
    }

    @Override // yo3.k
    public boolean ne(int i16, long j16) {
        return ((k) n0.c(k.class)).ne(i16, j16);
    }

    @Override // yo3.k
    public void s3(int i16) {
        ((k) n0.c(k.class)).s3(i16);
    }

    @Override // yo3.k
    public void ub() {
        try {
            ((k) n0.c(k.class)).ub();
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporter", "call rpsi failed :" + th6, null);
        }
    }

    @Override // yo3.k
    public void y6(int i16, int i17) {
        ((k) n0.c(k.class)).y6(i16, i17);
    }
}
