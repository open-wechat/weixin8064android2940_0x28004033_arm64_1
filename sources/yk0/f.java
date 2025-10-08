package yk0;

import al0.h;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.n;
import ok0.v;
import wk0.i;
import wk0.m;

@cv4.b
/* loaded from: classes4.dex */
public final class f extends w implements zk0.e {
    public zk0.f aa(String instanceName, String frameSetId) {
        al0.e eVarX0;
        o.g(instanceName, "instanceName");
        o.g(frameSetId, "frameSetId");
        String strC = bl0.b.c(instanceName);
        if (!(o.b(strC, "MagicWxGameDynamicCard") || o.b(strC, "MagicEcsKFDynamicCard"))) {
            return new zk0.f(null, 0, 3, null);
        }
        h hVar = (h) ((v) n0.c(v.class));
        hVar.getClass();
        HashMap map = hVar.f4137e;
        if (!map.containsKey(strC.concat(frameSetId)) && (eVarX0 = ((al0.f) ((n) hVar.f4136d).getValue()).x0(strC, frameSetId)) != null) {
            map.put(strC.concat(frameSetId), eVarX0);
        }
        al0.e eVar = (al0.e) map.get(strC.concat(frameSetId));
        int i16 = eVar != null ? eVar.field_frameSetHeight : 0;
        m2.j("MagicSclPlaceHolderService.SCL", "placeHolder, bizName: " + strC + ", frameSetId: " + frameSetId + ", cachedHeight: " + i16, null);
        zk0.f fVar = new zk0.f(null, 0, 3, null);
        fVar.f445368b = i16;
        String strAa = ((m) ((i) n0.c(i.class))).aa(strC, frameSetId);
        if (w6.k(strAa)) {
            fVar.f445367a = strAa;
        }
        return fVar;
    }
}
