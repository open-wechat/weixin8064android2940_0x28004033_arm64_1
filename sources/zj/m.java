package zj;

import bv4.n0;
import c70.c3;

/* loaded from: classes7.dex */
public final class m extends com.tencent.matrix.lifecycle.h {
    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        ((com.tencent.mm.feature.performance.q) ((c3) n0.c(c3.class))).da("AppBrand");
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        ((com.tencent.mm.feature.performance.q) ((c3) n0.c(c3.class))).fa("AppBrand");
    }
}
