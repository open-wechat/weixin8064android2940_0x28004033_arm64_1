package y9;

import android.graphics.Typeface;
import android.text.TextPaint;
import w3.p;

/* loaded from: classes12.dex */
public class b extends p {

    /* renamed from: a */
    public final /* synthetic */ TextPaint f432935a;

    /* renamed from: b */
    public final /* synthetic */ p f432936b;

    /* renamed from: c */
    public final /* synthetic */ c f432937c;

    public b(c cVar, TextPaint textPaint, p pVar) {
        this.f432937c = cVar;
        this.f432935a = textPaint;
        this.f432936b = pVar;
    }

    @Override // w3.p
    public void c(int i16) {
        c cVar = this.f432937c;
        cVar.a();
        cVar.f432948k = true;
        this.f432936b.c(i16);
    }

    @Override // w3.p
    public void d(Typeface typeface) {
        c cVar = this.f432937c;
        cVar.f432949l = Typeface.create(typeface, cVar.f432940c);
        cVar.d(this.f432935a, typeface);
        cVar.f432948k = true;
        this.f432936b.d(typeface);
    }
}
