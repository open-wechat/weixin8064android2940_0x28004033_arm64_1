package zl2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.vas.VASActivity;
import ph5.b1;

/* loaded from: classes.dex */
public final class b extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        FrameLayout frameLayout;
        super.onCreateAfter(bundle);
        if (!getIntent().getBooleanExtra("KEY_UI_CUSTOM_TITLE_BAR", false) || (frameLayout = (FrameLayout) findViewById(R.id.owo)) == null) {
            return;
        }
        AppCompatActivity activity = getActivity();
        VASActivity vASActivity = activity instanceof VASActivity ? (VASActivity) activity : null;
        if (vASActivity != null) {
            vASActivity.setMMTitle("");
            vASActivity.setBackBtnVisible(false);
            vASActivity.hideActionbarLine();
            vASActivity.hideActionBarOperationArea();
            androidx.appcompat.app.b supportActionBar = vASActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.o();
            }
        }
        frameLayout.setVisibility(0);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.dqe, (ViewGroup) null);
        frameLayout.addView(viewInflate);
        String stringExtra = getIntent().getStringExtra("KEY_UI_TITLE");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("KEY_UI_WORDS");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = getIntent().getStringExtra("KEY_UI_OPERATION_NAME");
        String str = stringExtra3 != null ? stringExtra3 : "";
        TextView textView = (TextView) viewInflate.findViewById(R.id.rkz);
        if (textView != null) {
            textView.setText(stringExtra);
            sj.a(textView);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.f40999rl0);
        if (textView2 != null) {
            textView2.setText(stringExtra2);
        }
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.rky);
        if (textView3 != null) {
            textView3.setText(str);
            sj.a(textView3);
        }
        View viewFindViewById = viewInflate.findViewById(R.id.rkx);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a(this));
            j42.o0.e(viewFindViewById, "I_also_post", 0, 0, false, true, b1.d(new oh5.l("banner_scene", Integer.valueOf(getIntent().getIntExtra("KEY_POST_TIPS_SCENE", 0)))), null, 78, null);
        }
    }
}
