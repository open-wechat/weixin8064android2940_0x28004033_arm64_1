package ye1;

import ff.c0;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class y implements ff.x {

    /* renamed from: b, reason: collision with root package name */
    public final ff.t f435108b;

    /* renamed from: c, reason: collision with root package name */
    public final ff.l f435109c;

    /* renamed from: d, reason: collision with root package name */
    public final ff.h f435110d;

    public y(ff.t weEffectManager, ff.l stickerApplyAdapter, ff.h makeupApplyAdapter, int i16, kotlin.jvm.internal.i iVar) {
        stickerApplyAdapter = (i16 & 2) != 0 ? new k(weEffectManager) : stickerApplyAdapter;
        makeupApplyAdapter = (i16 & 4) != 0 ? new i(weEffectManager) : makeupApplyAdapter;
        kotlin.jvm.internal.o.g(weEffectManager, "weEffectManager");
        kotlin.jvm.internal.o.g(stickerApplyAdapter, "stickerApplyAdapter");
        kotlin.jvm.internal.o.g(makeupApplyAdapter, "makeupApplyAdapter");
        this.f435108b = weEffectManager;
        this.f435109c = stickerApplyAdapter;
        this.f435110d = makeupApplyAdapter;
    }

    @Override // ff.t
    public void a(ff.s sVar, String str) {
        this.f435108b.a(sVar, str);
    }

    @Override // ff.t
    public void b(ff.r rVar, String str) {
        this.f435108b.b(rVar, str);
    }

    @Override // ff.j
    public boolean c(ff.f info) {
        kotlin.jvm.internal.o.g(info, "info");
        return ((i) this.f435110d).c(info);
    }

    @Override // ff.t
    public void clearFilters() {
        this.f435108b.clearFilters();
    }

    @Override // ff.j
    public boolean d(ff.d info) {
        kotlin.jvm.internal.o.g(info, "info");
        return ((i) this.f435110d).d(info);
    }

    @Override // ff.j
    public boolean e(ff.c info) {
        kotlin.jvm.internal.o.g(info, "info");
        return ((i) this.f435110d).e(info);
    }

    @Override // ff.t
    public void f() {
        this.f435108b.f();
    }

    @Override // ff.j
    public boolean g(ff.g info) {
        kotlin.jvm.internal.o.g(info, "info");
        return ((i) this.f435110d).g(info);
    }

    @Override // ff.t
    public void h(ff.q qVar, float f16) {
        this.f435108b.h(qVar, f16);
    }

    @Override // ff.j
    public boolean i(c0 info) {
        kotlin.jvm.internal.o.g(info, "info");
        return ((i) this.f435110d).i(info);
    }

    @Override // ff.t
    public boolean isEnabled() {
        return this.f435108b.isEnabled();
    }

    @Override // ff.t
    public void j(String str, float f16) {
        this.f435108b.j(str, f16);
    }

    @Override // ff.t
    public void k() {
        this.f435108b.k();
    }

    @Override // ff.n
    public boolean l(ff.s type, List stickerInfo, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(stickerInfo, "stickerInfo");
        return ((k) this.f435109c).l(type, stickerInfo, jSONObject);
    }

    @Override // com.tencent.rtmp.TXLivePusher.VideoCustomProcessListener
    public void onDetectFacePoints(float[] fArr) {
        this.f435108b.onDetectFacePoints(fArr);
    }

    @Override // com.tencent.rtmp.TXLivePusher.VideoCustomProcessListener
    public int onTextureCustomProcess(int i16, int i17, int i18) {
        return this.f435108b.onTextureCustomProcess(i16, i17, i18);
    }

    @Override // com.tencent.rtmp.TXLivePusher.VideoCustomProcessListener
    public void onTextureDestoryed() {
        this.f435108b.onTextureDestoryed();
    }
}
