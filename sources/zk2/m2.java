package zk2;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f445651d;

    /* renamed from: e */
    public /* synthetic */ Object f445652e;

    /* renamed from: f */
    public final /* synthetic */ r2 f445653f;

    /* renamed from: g */
    public final /* synthetic */ LinkedList f445654g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(r2 r2Var, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f445653f = r2Var;
        this.f445654g = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m2 m2Var = new m2(this.f445653f, this.f445654g, continuation);
        m2Var.f445652e = obj;
        return m2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:177|178|230|179) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:170|(1:172)(1:173)|174|228|175|(4:177|178|230|179)(1:180)|187) */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0156, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0158, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0159, code lost:
    
        r17 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x015b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("FinderLiveShoppingAutoScrollCommentView", r0, "", new java.lang.Object[0]);
        r0 = new com.tencent.mm.pluginsdk.ui.span.d0(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02ea  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:223:0x02ed -> B:132:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0301 -> B:227:0x0304). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.m2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
