package yb4;

import android.content.Context;
import com.tencent.mm.plugin.vlog.ui.plugin.timeedit.TimeEditorItemContainer;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes10.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ Context f433674d;

    /* renamed from: e */
    public final /* synthetic */ TimeEditorItemContainer f433675e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context, TimeEditorItemContainer timeEditorItemContainer) {
        super(2);
        this.f433674d = context;
        this.f433675e = timeEditorItemContainer;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String title = (String) obj;
        String menuString = (String) obj2;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(menuString, "menuString");
        Context context = this.f433674d;
        i1 i1Var = new i1(context, 1, true);
        i1Var.q(title, 17, 0);
        i1Var.f198461i = new w(i1Var, context, menuString);
        TimeEditorItemContainer timeEditorItemContainer = this.f433675e;
        i1Var.f198469q = new x(timeEditorItemContainer);
        i1Var.f198453d = new y(timeEditorItemContainer);
        return i1Var;
    }
}
