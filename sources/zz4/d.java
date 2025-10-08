package zz4;

import android.text.SpannableString;
import android.text.style.ImageSpan;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class d extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SpannableString f448487d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(SpannableString spannableString) {
        super(2);
        this.f448487d = spannableString;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ImageSpan[] imageSpanArr = (ImageSpan[]) this.f448487d.getSpans(((Number) obj).intValue(), ((Number) obj2).intValue(), ImageSpan.class);
        o.d(imageSpanArr);
        return Boolean.valueOf(!(imageSpanArr.length == 0));
    }
}
