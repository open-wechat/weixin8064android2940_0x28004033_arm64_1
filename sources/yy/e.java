package yy;

import android.content.Intent;
import kotlin.Result;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f440349d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f440350e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f440351f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Intent intent, String str, kotlinx.coroutines.q qVar) {
        super(3);
        this.f440349d = intent;
        this.f440350e = str;
        this.f440351f = qVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        ((Number) obj3).intValue();
        kotlinx.coroutines.q qVar = this.f440351f;
        if (zBooleanValue) {
            Intent intent = this.f440349d;
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", this.f440350e);
            Result.Companion companion = Result.INSTANCE;
            ((r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, str)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            ((r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, null)));
        }
        return f0.f319900a;
    }
}
