package z65;

import android.graphics.RectF;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import yo.r0;

/* loaded from: classes4.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f442105d;

    /* renamed from: e, reason: collision with root package name */
    public int f442106e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f442107f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f442108g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f442109h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f442108g = str;
        this.f442109h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f442108g, this.f442109h, continuation);
        cVar.f442107f = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.k] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, kotlinx.coroutines.flow.k] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objG;
        uh5.a aVar = uh5.a.f373049d;
        ?? r26 = this.f442106e;
        String str2 = this.f442109h;
        String str3 = this.f442108g;
        String str4 = "MicroMsg.ImageQueryGalleryViewModel";
        int i16 = 2;
        try {
        } catch (lf0.f unused) {
            str = "MicroMsg.ImageQueryGalleryViewModel";
        }
        if (r26 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f442107f;
            r0 r0Var = r0.f438043a;
            this.f442107f = kVar;
            this.f442106e = 1;
            objG = kotlinx.coroutines.l.g(p1.f293216c, new yo.v(str3, str2, null), this);
            r26 = kVar;
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (r26 != 1) {
                if (r26 == 2) {
                    ResultKt.throwOnFailure(obj);
                } else if (r26 != 3) {
                    if (r26 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                }
                return oh5.f0.f319900a;
            }
            kotlinx.coroutines.flow.k kVar2 = (kotlinx.coroutines.flow.k) this.f442107f;
            ResultKt.throwOnFailure(obj);
            objG = obj;
            r26 = kVar2;
        }
        String str5 = (String) objG;
        int i17 = 0;
        if (str5 == null || str5.length() == 0) {
            m2.j("MicroMsg.ImageQueryGalleryViewModel", "getImageKeywordPoint >> imagePath: " + str3 + ", keyword: " + str2 + ", result is null", null);
            oh5.l lVar = new oh5.l(str3, new ArrayList());
            this.f442107f = null;
            this.f442106e = 2;
            if (r26.emit(lVar, this) == aVar) {
                return aVar;
            }
        } else {
            m2.j("MicroMsg.ImageQueryGalleryViewModel", "getImageKeywordPoint >> imagePath: " + str3 + ", keyword: " + str2 + ", result: " + str5, null);
            ArrayList arrayList = new ArrayList();
            lf0.e jSONArray = new lf0.g(str5).getJSONArray("data");
            int length = jSONArray.length();
            int i18 = 0;
            while (i18 < length) {
                lf0.e eVarA = jSONArray.a(i18);
                lf0.e eVarA2 = eVarA.a(i17);
                lf0.e eVarA3 = eVarA.a(i16);
                lf0.e eVar = jSONArray;
                str = str4;
                try {
                    arrayList.add(new RectF((float) eVarA2.getDouble(i17), (float) eVarA2.getDouble(1), (float) eVarA3.getDouble(i17), (float) eVarA3.getDouble(1)));
                    i18++;
                    jSONArray = eVar;
                    str4 = str;
                    i16 = 2;
                    i17 = 0;
                } catch (lf0.f unused2) {
                    m2.j(str, "parse json error", null);
                    oh5.l lVar2 = new oh5.l(str3, new ArrayList());
                    this.f442107f = null;
                    this.f442105d = null;
                    this.f442106e = 4;
                    if (r26.emit(lVar2, this) == aVar) {
                        return aVar;
                    }
                    return oh5.f0.f319900a;
                }
            }
            str = str4;
            oh5.l lVar3 = new oh5.l(str3, arrayList);
            this.f442107f = r26;
            this.f442105d = str3;
            this.f442106e = 3;
            if (r26.emit(lVar3, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
