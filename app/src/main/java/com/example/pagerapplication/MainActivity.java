package com.example.pagerapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.ViewPager;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    private FrameLayout mRoot;
    private ViewPager mPager;
    private ViewPagerAdapter mPagerAdapter;
    private Button mButtonAdd;
    private Button mButtonDel;
    private int mPageCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        addViews();
    }

    /**
     * View初期化
     */
    private void initViews() {
        Objects.requireNonNull(mRoot = findViewById(R.id.main));
        Objects.requireNonNull(mPager = findViewById(R.id.pager));
        mPagerAdapter = new ViewPagerAdapter();
        mPager.setAdapter(mPagerAdapter);

        initButtons();
    }

    /**
     * ボタン初期化
     */
    private void initButtons() {
        Objects.requireNonNull(mButtonAdd = findViewById(R.id.button_add));
        Objects.requireNonNull(mButtonDel = findViewById(R.id.button_del));

        mButtonAdd.setOnClickListener(this::addView);
        mButtonDel.setOnClickListener(this::deleteView);
    }

    /**
     * 3ページ追加
     */
    private void addViews() {
        addView(1);
        addView(2);
        addView(3);
    }

    /**
     * Pagerのページ追加
     * @param number Viewに表示する番号
     */
    private void addView(int number) {
        FrameLayout page = Utils.inflate(this, R.layout.page_layout);
        if (page == null) {
            return;
        }
        TextView textView = page.findViewById(R.id.textLabel);
        textView.setText(String.valueOf(number));

        mPagerAdapter.add(page);
        mPageCount++;
    }

    /**
     * 最後のページを削除する
     */
    private void deleteView() {
        if (mPageCount <= 0) {
            return;
        }
        mPagerAdapter.remove(mPageCount-- - 1);
    }

    /**
     * Addボタンクリック処理
     * PagerにView追加
     * @param v ボタンView
     */
    private void addView(View v) {
        addView(mPageCount + 1);
    }

    /**
     * Delボタンクリック処理
     * Pager最後のページを削除する
     * @param v ボタンView
     */
    private void deleteView(View v) {
        deleteView();
    }
}