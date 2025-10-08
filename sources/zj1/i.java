package zj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.iam.biz.v;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public final class i implements v {

    /* renamed from: a */
    public final /* synthetic */ xj1.h f445216a;

    /* renamed from: b */
    public final /* synthetic */ String f445217b;

    /* renamed from: c */
    public final /* synthetic */ int f445218c;

    public i(xj1.h hVar, String str, int i16) {
        this.f445216a = hVar;
        this.f445217b = str;
        this.f445218c = i16;
    }

    @Override // com.tencent.wechat.iam.biz.v
    public final void complete(int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        xj1.h hVar = this.f445216a;
        xj1.e eVarO0 = hVar.O0("bizfansnofiticationholder@bizfansmsg");
        String str = this.f445217b;
        eVarO0.field_digest = str;
        eVarO0.field_updateTime = this.f445218c * 1000;
        eVarO0.field_unReadCount = i16;
        eVarO0.field_readStatus = 0;
        hVar.replace(eVarO0, true);
        m2.j("BizFans.BizFansUtil", "subscribeNotificationDigestUpdated, digest update " + str + ", redDotCount: " + i16, null);
    }
}
