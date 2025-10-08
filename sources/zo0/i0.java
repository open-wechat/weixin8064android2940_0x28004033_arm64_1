package zo0;

import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.widgets.MJEditText;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public abstract class i0 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {

    /* renamed from: y, reason: collision with root package name */
    public final u f446475y;

    /* renamed from: z, reason: collision with root package name */
    public final h0 f446476z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446475y = new u(this);
        this.f446476z = new h0(this);
    }

    public void e4() {
    }

    public abstract dq0.c f4(e eVar);

    public abstract String g4();

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /* renamed from: h4, reason: merged with bridge method [inline-methods] */
    public void T3(t panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        panel.setKeyBoardStatusListener(this.f446475y);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.cgz);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(a0.f446457d);
        }
        ArrayList arrayList = new ArrayList(2);
        int i16 = 0;
        while (i16 < 2) {
            e.f446464d.getClass();
            arrayList.add(f4(i16 == 0 ? e.f446465e : e.f446466f));
            i16++;
        }
        panel.K(arrayList, this.f446476z);
        panel.getEditText().setHint(g4());
        panel.getDeleteBtn().setOnClickListener(new b0(this, panel));
        panel.getSecondDeleteBtn().setOnClickListener(new c0(this, panel));
        panel.getDoneBtn().setOnClickListener(new d0(this));
        panel.getEditText().addTextChangedListener(new v(panel, this));
        panel.getEditText().setOnFocusChangeListener(new e0(panel));
        panel.getSecondEditText().addTextChangedListener(new w(panel, this));
        panel.getSecondEditText().setOnFocusChangeListener(new f0(panel));
        panel.getEditText().setOnTouchListener(g0.f446471d);
        panel.getSecondEditText().setOnTouchListener(x.f446498d);
        panel.getEditText().setOnClickListener(new y(this));
        panel.getSecondEditText().setOnClickListener(new z(this));
    }

    public void i4(CharSequence charSequence) {
    }

    public abstract void j4(CharSequence charSequence);

    public final void k4(String text) {
        MJEditText editText;
        MJEditText editText2;
        kotlin.jvm.internal.o.g(text, "text");
        t tVar = (t) this.f65158w;
        if (tVar != null && (editText2 = tVar.getEditText()) != null) {
            editText2.setText(text);
        }
        t tVar2 = (t) this.f65158w;
        if (tVar2 == null || (editText = tVar2.getEditText()) == null) {
            return;
        }
        editText.setSelection(text.length());
    }

    public final void l4(String text) {
        MJEditText secondEditText;
        MJEditText secondEditText2;
        kotlin.jvm.internal.o.g(text, "text");
        t tVar = (t) this.f65158w;
        if (tVar != null && (secondEditText2 = tVar.getSecondEditText()) != null) {
            secondEditText2.setText(text);
        }
        t tVar2 = (t) this.f65158w;
        if (tVar2 == null || (secondEditText = tVar2.getSecondEditText()) == null) {
            return;
        }
        secondEditText.setSelection(text.length());
    }
}
