package yr2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: c */
    public static final l f438968c = new l(null);

    /* renamed from: d */
    public static final oh5.g f438969d = oh5.h.a(k.f438966d);

    /* renamed from: a */
    public final ConcurrentLinkedQueue f438970a = new ConcurrentLinkedQueue();

    /* renamed from: b */
    public final HashSet f438971b = new HashSet();

    public n(kotlin.jvm.internal.i iVar) {
    }

    public final void a(c item) {
        kotlin.jvm.internal.o.g(item, "item");
        HashSet hashSet = this.f438971b;
        String str = item.f438946d;
        if (!hashSet.contains(str)) {
            this.f438970a.offer(item);
            hashSet.add(str);
        } else {
            m2.j("ForceNotifyItemMgr", "add info failed, historyIdSet contains " + str, null);
        }
    }
}
