package zv4;

import bv4.n0;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wv4.i f447750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f447751e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f447752f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f447753g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ UDRConstants$UDRResourceScene f447754h;

    public v(wv4.i iVar, String str, String str2, int i16, UDRConstants$UDRResourceScene uDRConstants$UDRResourceScene) {
        this.f447750d = iVar;
        this.f447751e = str;
        this.f447752f = str2;
        this.f447753g = i16;
        this.f447754h = uDRConstants$UDRResourceScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f447753g;
        String str = this.f447752f;
        String str2 = this.f447751e;
        wv4.i iVar = this.f447750d;
        if (iVar != null) {
            iVar.b(str2, str, i16);
            return;
        }
        wv4.h hVarGa = ((v0) ((c0) n0.c(c0.class))).ga(str2);
        if (hVarGa != null) {
            hVarGa.onCallBackCheckSuccess(str2, str, i16, this.f447754h);
        }
    }
}
