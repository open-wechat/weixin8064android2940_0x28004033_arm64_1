package yl3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes9.dex */
public final class e implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f437667d;

    public e(ArrayList arrayList) {
        this.f437667d = arrayList;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        vl3.a aVar = (vl3.a) obj;
        if (aVar != null) {
            m2.j("MicroMsg.ExclusiveRemoteDataSource", "avail data receive " + aVar.f384297d.f438757d, null);
            this.f437667d.add(aVar);
        }
        return f0.f319900a;
    }
}
