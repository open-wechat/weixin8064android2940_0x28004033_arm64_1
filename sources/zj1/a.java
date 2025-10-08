package zj1;

import com.tencent.wechat.iam.biz.u;
import com.tencent.wechat.iam.biz.v;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a implements v {

    /* renamed from: a */
    public final /* synthetic */ xj1.e f445203a;

    /* renamed from: b */
    public final /* synthetic */ xj1.h f445204b;

    /* renamed from: c */
    public final /* synthetic */ String f445205c;

    /* renamed from: d */
    public final /* synthetic */ int f445206d;

    public a(xj1.e eVar, xj1.h hVar, String str, int i16) {
        this.f445203a = eVar;
        this.f445204b = hVar;
        this.f445205c = str;
        this.f445206d = i16;
    }

    @Override // com.tencent.wechat.iam.biz.v
    public final void complete(int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String strC = u.f203017b.c();
        o.f(strC, "getPersonalCenterBizSync(...)");
        String strA = l.a(strC);
        xj1.e eVar = this.f445203a;
        eVar.field_selfBiz = strA;
        eVar.field_placedFlag = 100L;
        eVar.field_unReadCount = i16;
        eVar.field_digest = this.f445205c;
        eVar.field_updateTime = this.f445206d * 1000;
        this.f445204b.replace(eVar, true);
    }
}
