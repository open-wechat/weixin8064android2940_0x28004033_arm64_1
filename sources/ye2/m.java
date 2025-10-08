package ye2;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import sf2.j5;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedDeleteEvent f435165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FeedDeleteEvent feedDeleteEvent) {
        super(1);
        this.f435165d = feedDeleteEvent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j5 it = (j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.getItemId() == this.f435165d.f51594g.f212690a);
    }
}
