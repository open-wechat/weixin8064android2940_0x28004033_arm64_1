package zk4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final b f445927d = new b();

    public b() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        CheckBox checkBox;
        View it = (View) obj;
        o.g(it, "it");
        ViewGroup viewGroup = it instanceof ViewGroup ? (ViewGroup) it : null;
        return Boolean.valueOf((viewGroup == null || (checkBox = (CheckBox) viewGroup.findViewById(R.id.a9h)) == null) ? false : checkBox.isChecked());
    }
}
