package zd2;

import android.content.Intent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import wq4.bh1;
import wq4.s62;

/* loaded from: classes.dex */
public final class q6 {

    /* renamed from: a */
    public final tb2.e f444028a;

    /* renamed from: b */
    public final String f444029b;

    /* renamed from: c */
    public List f444030c;

    /* renamed from: d */
    public List f444031d;

    /* renamed from: e */
    public int f444032e;

    /* renamed from: f */
    public int f444033f;

    /* renamed from: g */
    public final ArrayList f444034g;

    /* renamed from: h */
    public final ArrayList f444035h;

    /* renamed from: i */
    public boolean f444036i;

    /* renamed from: j */
    public bh1 f444037j;

    /* renamed from: k */
    public Boolean f444038k;

    /* renamed from: l */
    public int f444039l;

    /* renamed from: m */
    public s62 f444040m;

    /* renamed from: n */
    public boolean f444041n;

    /* renamed from: o */
    public boolean f444042o;

    /* renamed from: p */
    public String f444043p;

    public q6(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444028a = liveContext;
        this.f444029b = "Finder.LiveWhiteSlice";
        this.f444034g = new ArrayList();
        this.f444035h = new ArrayList();
        this.f444038k = Boolean.FALSE;
        Pattern pattern = ah0.v.f3296a;
        this.f444039l = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(int r8) {
        /*
            r7 = this;
            r0 = 1
            boolean r1 = ah0.v.y(r8, r0)
            if (r1 == 0) goto L16
            java.util.List r1 = r7.f444031d
            if (r1 == 0) goto L10
            int r1 = r1.size()
            goto L11
        L10:
            r1 = 0
        L11:
            if (r1 > 0) goto L16
            r1 = r8 & (-2)
            goto L17
        L16:
            r1 = r8
        L17:
            r2 = 2
            boolean r3 = ah0.v.y(r8, r2)
            java.util.ArrayList r4 = r7.f444034g
            if (r3 == 0) goto L28
            int r3 = r4.size()
            if (r3 > 0) goto L28
            r1 = r8 & (-3)
        L28:
            r3 = 4
            boolean r5 = ah0.v.y(r8, r3)
            java.util.ArrayList r6 = r7.f444035h
            if (r5 == 0) goto L39
            int r5 = r6.size()
            if (r5 > 0) goto L39
            r1 = r8 & (-5)
        L39:
            boolean r0 = ah0.v.y(r8, r0)
            if (r0 != 0) goto L46
            java.util.List r0 = r7.f444031d
            if (r0 == 0) goto L46
            r0.clear()
        L46:
            boolean r0 = ah0.v.y(r8, r2)
            if (r0 != 0) goto L4f
            r4.clear()
        L4f:
            boolean r0 = ah0.v.y(r8, r3)
            if (r0 != 0) goto L58
            r6.clear()
        L58:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "checkVisibilityMode oriMode:"
            r0.<init>(r2)
            r0.append(r8)
            java.lang.String r8 = " finalMode:"
            r0.append(r8)
            r0.append(r1)
            java.lang.String r8 = r0.toString()
            r0 = 0
            java.lang.String r2 = r7.f444029b
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.q6.a(int):int");
    }

    public final void b() {
        LinkedList list;
        LinkedList list2;
        LinkedList list3;
        if (this.f444032e == 0) {
            this.f444034g.clear();
            this.f444035h.clear();
            List list4 = this.f444031d;
            if (list4 != null) {
                list4.clear();
            }
            s62 s62Var = this.f444040m;
            if (s62Var != null && (list3 = s62Var.getList(0)) != null) {
                list3.clear();
            }
            s62 s62Var2 = this.f444040m;
            if (s62Var2 != null && (list2 = s62Var2.getList(2)) != null) {
                list2.clear();
            }
            s62 s62Var3 = this.f444040m;
            if (s62Var3 == null || (list = s62Var3.getList(3)) == null) {
                return;
            }
            list.clear();
        }
    }

    public final void c(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        List list = this.f444030c;
        intent.putExtra("KEY_PARAMS_WHITE_LIST", list instanceof Serializable ? (Serializable) list : null);
        List list2 = this.f444031d;
        intent.putExtra("KEY_PARAMS_CHOOSE_WHITE_LIST", list2 instanceof Serializable ? (Serializable) list2 : null);
        intent.putStringArrayListExtra("KEY_PARAMS_CHOOSE_WHITE_LIST_ROOM", this.f444034g);
        intent.putStringArrayListExtra("KEY_PARAMS_CHOOSE_WHITE_LIST_USER", this.f444035h);
        bh1 bh1Var = this.f444037j;
        intent.putExtra("KEY_PARAMS_LIVE_CHARGE", bh1Var != null ? bh1Var.toByteArray() : null);
        s62 s62Var = this.f444040m;
        intent.putExtra("KEY_PARAMS_LIVE_PART_WHITE_LIST", s62Var != null ? s62Var.toByteArray() : null);
        intent.putExtra("KEY_PARAMS_VISIBILITY_MODE", this.f444032e);
        intent.putExtra("KEY_PARAMS_IS_TEST_LIVE", this.f444033f == 1);
        LinkedList linkedList = ((v0) this.f444028a.a(v0.class)).U3.f422782a;
        if (true ^ linkedList.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.addAll(linkedList);
            intent.putStringArrayListExtra("KEY_PARAMS_LUCKY_MONEY_LIST", arrayList);
        }
    }

    public final boolean d() {
        return this.f444037j != null;
    }

    public final boolean e() {
        return this.f444034g.size() == 1 && ah0.v.y(this.f444032e, 2) && !ah0.v.y(this.f444032e, 5);
    }

    public final boolean f() {
        if (!this.f444035h.isEmpty() || !this.f444034g.isEmpty()) {
            return false;
        }
        List list = this.f444031d;
        return list == null || list.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public final void g(Intent intent) {
        bh1 bh1Var;
        s62 s62Var;
        byte[] byteArrayExtra;
        byte[] byteArrayExtra2;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("KEY_PARAMS_CHOOSE_WHITE_LIST") : null;
        this.f444031d = kotlin.jvm.internal.m0.g(serializableExtra) ? (List) serializableExtra : null;
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("KEY_PARAMS_CHOOSE_WHITE_LIST_ROOM") : null;
        if (stringArrayListExtra != null) {
            ArrayList arrayList = this.f444034g;
            arrayList.clear();
            arrayList.addAll(stringArrayListExtra);
        }
        ArrayList<String> stringArrayListExtra2 = intent != null ? intent.getStringArrayListExtra("KEY_PARAMS_CHOOSE_WHITE_LIST_USER") : null;
        if (stringArrayListExtra2 != null) {
            ArrayList arrayList2 = this.f444035h;
            arrayList2.clear();
            arrayList2.addAll(stringArrayListExtra2);
        }
        if (intent == null || (byteArrayExtra2 = intent.getByteArrayExtra("KEY_PARAMS_LIVE_CHARGE")) == null) {
            bh1Var = null;
        } else {
            bh1Var = new bh1();
            bh1Var.parseFrom(byteArrayExtra2);
        }
        i(bh1Var);
        this.f444038k = intent != null ? Boolean.valueOf(intent.getBooleanExtra("KEY_PARAMS_LIVE_CHARGE_VIP_FREE", false)) : null;
        this.f444039l = intent != null ? intent.getIntExtra("KEY_PARAMS_LIVE_CHARGE_FREE_FLAG", 0) : 0;
        if (intent == null || (byteArrayExtra = intent.getByteArrayExtra("KEY_PARAMS_LIVE_PART_WHITE_LIST")) == null) {
            s62Var = null;
        } else {
            s62Var = new s62();
            s62Var.parseFrom(byteArrayExtra);
        }
        j(s62Var);
        int intExtra = intent != null ? intent.getIntExtra("KEY_PARAMS_VISIBILITY_MODE", 0) : 0;
        this.f444032e = a(intExtra);
        this.f444033f = intent != null ? intent.getBooleanExtra("KEY_PARAMS_IS_TEST_LIVE", false) : 0;
        b();
        com.tencent.mm.sdk.platformtools.m2.j(this.f444029b, "anchorChooseMode:" + intExtra, null);
    }

    public final void h(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f444029b, "set isBussinessVisitor:" + z16 + ",ori value:" + this.f444036i, null);
        this.f444036i = z16;
    }

    public final void i(bh1 bh1Var) {
        StringBuilder sb6 = new StringBuilder("liveChargePost:");
        qd2.a aVar = qd2.a.f335566a;
        sb6.append(aVar.k(bh1Var));
        sb6.append(",ori value:");
        sb6.append(aVar.k(this.f444037j));
        com.tencent.mm.sdk.platformtools.m2.j(this.f444029b, sb6.toString(), null);
        this.f444037j = bh1Var;
    }

    public final void j(s62 s62Var) {
        StringBuilder sb6 = new StringBuilder("partWhiteList:");
        qd2.a aVar = qd2.a.f335566a;
        sb6.append(aVar.q(s62Var));
        sb6.append(",ori value:");
        sb6.append(aVar.q(this.f444040m));
        com.tencent.mm.sdk.platformtools.m2.j(this.f444029b, sb6.toString(), null);
        this.f444040m = s62Var;
    }
}
