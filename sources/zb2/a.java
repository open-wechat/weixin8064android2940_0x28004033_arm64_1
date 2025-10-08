package zb2;

/* loaded from: classes3.dex */
public interface a {
    default void onAcceptMicNewPkTimeout(String str) {
    }

    void onAcceptMicTimeout(String str);

    void onApplyBattleTimeout();

    default void onApplyMicNewPkTimeout(String str) {
    }

    void onApplyMicTimeout();

    void onRandomMatchTimeout();
}
