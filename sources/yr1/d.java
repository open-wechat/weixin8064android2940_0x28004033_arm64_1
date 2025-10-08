package yr1;

import com.tencent.mm.plugin.datareport.sample.KotlinSampleUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class d implements oq1.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ KotlinSampleUI f438936a;

    public d(KotlinSampleUI kotlinSampleUI) {
        this.f438936a = kotlinSampleUI;
    }

    @Override // oq1.d
    public final void a(Object info) {
        kotlin.jvm.internal.o.g(info, "info");
        m2.e(this.f438936a.e, "[obtainContextId] page info : " + info, null);
    }
}
