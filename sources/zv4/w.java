package zv4;

import bv4.n0;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;

/* loaded from: classes8.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wv4.i f447755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f447756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f447757f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f447758g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f447759h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f447760i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ UDRConstants$UDRResourceScene f447761m;

    public w(wv4.i iVar, int i16, int i17, String str, String str2, int i18, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) {
        this.f447755d = iVar;
        this.f447756e = i16;
        this.f447757f = i17;
        this.f447758g = str;
        this.f447759h = str2;
        this.f447760i = i18;
        this.f447761m = uDRConstants$UDRResourceScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wv4.i iVar = this.f447755d;
        if (iVar != null) {
            iVar.a(this.f447756e, this.f447757f, this.f447758g, this.f447759h, this.f447760i);
            return;
        }
        wv4.h hVarGa = ((v0) ((c0) n0.c(c0.class))).ga(this.f447758g);
        if (hVarGa != null) {
            hVarGa.onCallBackFail(this.f447756e, this.f447757f, this.f447758g, this.f447759h, this.f447760i, this.f447761m);
        }
    }
}
