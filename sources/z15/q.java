package z15;

import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.modelimage.o0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.gallery.n0;
import d30.c0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.n8;
import ph5.p0;

/* loaded from: classes3.dex */
public final class q implements l43.i {

    /* renamed from: d, reason: collision with root package name */
    public final long f441116d;

    /* renamed from: e, reason: collision with root package name */
    public final String f441117e;

    /* renamed from: f, reason: collision with root package name */
    public k f441118f;

    /* renamed from: g, reason: collision with root package name */
    public o43.a f441119g;

    /* renamed from: h, reason: collision with root package name */
    public List f441120h;

    /* renamed from: i, reason: collision with root package name */
    public int f441121i;

    /* renamed from: m, reason: collision with root package name */
    public int f441122m;

    /* renamed from: n, reason: collision with root package name */
    public int f441123n;

    /* renamed from: o, reason: collision with root package name */
    public int f441124o;

    /* renamed from: p, reason: collision with root package name */
    public int f441125p;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f441126q;

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f441127r;

    /* renamed from: s, reason: collision with root package name */
    public final q3 f441128s;

    public q(long j16, String talker, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f441116d = j16;
        this.f441117e = talker;
        this.f441118f = k.f441106d;
        this.f441126q = new HashMap();
        this.f441127r = new HashMap();
        this.f441128s = new q3();
        this.f441120h = new LinkedList();
    }

    public final List a(long j16, boolean z16) {
        m2.j("MediaGallery.MsgRangeList", "start loadMsgInfo, currentMsgId = " + j16 + ", forward = " + z16, null);
        List listM = n0.C ? n8.b().k().m(this.f441117e, n0.B, j16, 10, z16) : ((k8) n8.b().v()).z4(this.f441117e, j16, 10, z16);
        if (listM == null || listM.size() == 0) {
            m2.s("MediaGallery.MsgRangeList", "loadMsgInfo fail, addedMsgList is null, forward = " + z16, null);
            return p0.f327427d;
        }
        m2.j("MediaGallery.MsgRangeList", "loadMsgInfo done, new added list, size = " + listM.size() + ", forward = " + z16, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        int size = listM.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (n0.K((i8) listM.get(i16))) {
                Object obj = listM.get(i16);
                kotlin.jvm.internal.o.d(obj);
                arrayList.add(Long.valueOf(((i8) obj).getMsgId()));
            }
        }
        ((c30.i) ((c0) bv4.n0.c(c0.class))).getClass();
        o0 o0VarYa = c2.ya();
        Long[] lArr = (Long[]) arrayList.toArray(new Long[0]);
        for (e0 e0Var : o0VarYa.H2(this.f441117e, (Long[]) Arrays.copyOf(lArr, lArr.length)).values()) {
            this.f441127r.put(Long.valueOf(e0Var.f66876a), e0Var);
            long j17 = e0Var.f66877b;
            if (j17 != 0) {
                this.f441126q.put(Long.valueOf(j17), e0Var);
            }
        }
        m2.j("MediaGallery.MsgRangeList", "loadImgInfo spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return listM;
    }

    public final List b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new g((i8) it.next()));
        }
        return arrayList;
    }

    @Override // l43.i
    public int d() {
        return this.f441120h.size();
    }

    @Override // l43.i
    public Object e(int i16) {
        i8 i8Var = (i8) this.f441120h.get(i16);
        if (i8Var == null) {
            return null;
        }
        return new g(i8Var);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("AutoList, Size = " + this.f441120h.size());
        sb6.append("; Content = {");
        for (i8 i8Var : this.f441120h) {
            kotlin.jvm.internal.o.d(i8Var);
            sb6.append(i8Var.getMsgId());
            sb6.append(",");
        }
        sb6.append("}");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
