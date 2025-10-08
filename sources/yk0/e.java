package yk0;

import al0.h;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;
import oh5.n;
import ok0.v;
import wk0.i;
import wk0.m;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f437479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f437480e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f437481f;

    public e(int i16, String str, String str2) {
        this.f437479d = i16;
        this.f437480e = str;
        this.f437481f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f437479d;
        if (i16 <= 1) {
            m2.e("MagicSclPlaceHolderService.SCL", "updateHeight, ignore too small", null);
            return;
        }
        v vVar = (v) n0.c(v.class);
        String str = this.f437480e;
        String strC = bl0.b.c(str);
        h hVar = (h) vVar;
        hVar.getClass();
        String frameSetId = this.f437481f;
        o.g(frameSetId, "frameSetId");
        boolean zUpdate = false;
        if (i16 != 0) {
            oh5.g gVar = hVar.f4136d;
            al0.e eVarX0 = ((al0.f) ((n) gVar).getValue()).x0(strC, frameSetId);
            if ((eVarX0 == null ? 0 : eVarX0.field_frameSetHeight) != i16) {
                al0.e eVar = new al0.e();
                eVar.field_bizName = strC;
                eVar.field_frameSetName = bl0.a.b(frameSetId);
                String strM0 = wk5.n0.m0(frameSetId, "-", frameSetId);
                eVar.field_frameSetRootPath = wk5.n0.o0(strM0, "_", strM0);
                eVar.field_frameSetHeight = i16;
                hVar.f4137e.put(strC.concat(frameSetId), eVar);
                al0.f fVar = (al0.f) ((n) gVar).getValue();
                fVar.getClass();
                zUpdate = fVar.x0(strC, frameSetId) != null ? fVar.update(eVar, "bizName", "frameSetName", "frameSetRootPath") : fVar.insert(eVar);
            }
        }
        if (zUpdate) {
            String strAa = ((m) ((i) n0.c(i.class))).aa(str, frameSetId);
            m2.s("MagicSclPlaceHolderService.SCL", "updateHeight, height changed, delete local cover " + strAa + ", ret: " + w6.h(strAa) + ", dpHeight: " + i16, null);
        }
    }
}
