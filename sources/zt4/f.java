package zt4;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f447416d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        b bVar = BusinessStackRecorder.f182699f;
        q3 q3Var = new q3("BusinessStackRecorder", e.f447415d);
        q3Var.setLogging(false);
        return q3Var;
    }
}
