package yv1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f439918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f439919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f439920f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int[] f439921g;

    public j(p pVar, int i16, a1 a1Var, int[] iArr) {
        this.f439918d = pVar;
        this.f439919e = i16;
        this.f439920f = a1Var;
        this.f439921g = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (p.a(this.f439918d, this.f439919e, this.f439920f, this.f439921g)) {
            return;
        }
        m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "instance.scanImp failed!!!", null);
    }
}
