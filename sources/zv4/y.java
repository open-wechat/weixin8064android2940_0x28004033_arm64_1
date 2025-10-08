package zv4;

import bv4.n0;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;

/* loaded from: classes8.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wv4.i f447763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f447764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f447765f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f447766g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ UDRConstants$UDRResourceScene f447767h;

    public y(wv4.i iVar, String str, String str2, int i16, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) {
        this.f447763d = iVar;
        this.f447764e = str;
        this.f447765f = str2;
        this.f447766g = i16;
        this.f447767h = uDRConstants$UDRResourceScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f447766g;
        String str = this.f447765f;
        String str2 = this.f447764e;
        wv4.i iVar = this.f447763d;
        if (iVar != null) {
            iVar.c(str2, str, i16);
            return;
        }
        wv4.h hVarGa = ((v0) ((c0) n0.c(c0.class))).ga(str2);
        if (hVarGa != null) {
            hVarGa.onCallBackSuccess(str2, str, i16, this.f447767h);
        }
    }
}
