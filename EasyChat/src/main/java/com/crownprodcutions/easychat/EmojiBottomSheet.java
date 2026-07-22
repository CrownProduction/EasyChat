package com.crownprodcutions.easychat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class EmojiBottomSheet extends BottomSheetDialogFragment {

    public interface OnEmojiClickListener {
        void onEmojiClick(String emoji);
    }

    private final OnEmojiClickListener listener;

    private final String[] EMOJIS = {
            "😀","😁","😂","🤣","😃","😄","😅","😆","😉","😊",
            "😋","😎","😍","😘","🥰","😗","😙","😚","🙂","🤗",
            "🤩","🤔","🤨","😐","😑","😶","🙄","😏","😣","😥",
            "😮","🤐","😯","😪","😫","🥱","😴","😌","😛","😜",
            "😝","🤤","😒","😓","😔","😕","🙃","🤑","😲","☹️",
            "🙁","😖","😞","😟","😤","😢","😭","😦","😧","😨",
            "😩","🤯","😬","😰","😱","🥵","🥶","😳","🤪","😵",
            "😡","😠","🤬","😷","🤒","🤕","🤢","🤮","🥴","😇",
            "🥳","🥸","🤠","🤡","🤥","🤫","🤭","🧐","😈","👿",
            "👋","🤚","🖐️","✋","🖖","👌","🤌","✌️","🤞","🖕",
            "👍","👎","✊","👊","🤛","🤜","👏","🙌","👐","🤲",
            "❤️","🧡","💛","💚","💙","💜","🖤","🤍","🤎","💔",
            "🔥","✨","🎉","🎊","🎈","🎁","🏆","🥇","⭐","🌟"
    };

    public EmojiBottomSheet(OnEmojiClickListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        RecyclerView recyclerView = new RecyclerView(requireContext());
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 8));
        recyclerView.setAdapter(new EmojiAdapter(EMOJIS, emoji -> {
            listener.onEmojiClick(emoji);
            dismiss();
        }));

        int padding = dpToPx(12);
        recyclerView.setPadding(padding, padding, padding, padding);
        recyclerView.setClipToPadding(false);

        return recyclerView;
    }

    @Override
    public void onStart() {
        super.onStart();

        // Get the bottom sheet dialog and its behavior
        BottomSheetDialog dialog = (BottomSheetDialog) getDialog();
        if (dialog != null) {
            View bottomSheet = dialog.findViewById(com.google.android.material.R.id.design_bottom_sheet);
            if (bottomSheet != null) {
                BottomSheetBehavior<View> behavior = BottomSheetBehavior.from(bottomSheet);

                // Set fixed height — adjust 280 to your liking
                int peekHeight = dpToPx(280);
                behavior.setPeekHeight(peekHeight);

                // Prevent expanding beyond peek height
                behavior.setState(BottomSheetBehavior.STATE_COLLAPSED);
                behavior.setFitToContents(true);
                behavior.setSkipCollapsed(false);

                // Lock height — disable dragging up to full screen
                bottomSheet.getLayoutParams().height = peekHeight;
                bottomSheet.requestLayout();
            }
        }
    }

    private int dpToPx(int dp) {
        return (int) (dp * requireContext().getResources().getDisplayMetrics().density);
    }
}