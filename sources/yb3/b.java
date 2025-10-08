package yb3;

import bv4.n0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import us4.i;
import wb3.l0;
import wq4.dj4;
import wq4.ej4;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lyb3/b;", "Lxb3/a;", "Lwq4/dj4;", "Lwq4/ej4;", "", "cmdId", "", "taskId", "<init>", "(Ljava/lang/String;I)V", "plugin-newlife_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class b extends xb3.a<dj4, ej4> {

    /* renamed from: e */
    public final String f433619e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String cmdId, int i16) {
        super(cmdId, i16);
        o.g(cmdId, "cmdId");
        this.f433619e = "MicroMsg.NewLife.NewLifeGetImageTagListHandler";
    }

    @Override // xb3.a
    public void a(f fVar, xb3.d asyncCallback) {
        LinkedList list;
        dj4 dj4Var = (dj4) fVar;
        o.g(asyncCallback, "asyncCallback");
        if (dj4Var != null && (list = dj4Var.getList(0)) != null) {
            LinkedList linkedList = list.isEmpty() ^ true ? list : null;
            if (linkedList != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(linkedList);
                LifecycleScope lifecycleScopeFa = ((l0) n0.c(l0.class)).fa();
                if (lifecycleScopeFa == null || i.d(lifecycleScopeFa, null, new a(arrayList, asyncCallback, this, linkedList, null), 1, null) == null) {
                    asyncCallback.a(null, -1, "host or scope not found");
                    return;
                }
                return;
            }
        }
        asyncCallback.a(null, -2, "request image path list is empty");
    }
}
