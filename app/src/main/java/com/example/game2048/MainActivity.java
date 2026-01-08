package com.example.game2048;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GestureDetectorCompat;

public class MainActivity extends AppCompatActivity {
    private GameGrid gameGrid;
    private GridLayout gridLayout;
    private TextView scoreText;
    private TextView bestText;
    private TextView overlayMessage;
    private FrameLayout gameOverlay;
    private Button tryAgainButton;
    private GestureDetectorCompat gestureDetector;
    private TextView[][] tileViews;
    private View[][] cellBackgrounds;
    private boolean showingWinMessage = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gameGrid = new GameGrid();

        gridLayout = findViewById(R.id.gridLayout);
        scoreText = findViewById(R.id.scoreText);
        bestText = findViewById(R.id.bestText);
        overlayMessage = findViewById(R.id.overlayMessage);
        gameOverlay = findViewById(R.id.gameOverlay);
        tryAgainButton = findViewById(R.id.tryAgainButton);

        Button newGameButton = findViewById(R.id.newGameButton);
        newGameButton.setOnClickListener(v -> startNewGame());

        tryAgainButton.setOnClickListener(v -> {
            if (showingWinMessage) {
                gameOverlay.setVisibility(View.GONE);
                showingWinMessage = false;
            } else {
                startNewGame();
            }
        });

        gestureDetector = new GestureDetectorCompat(this, new GestureListener());

        initializeGridLayout();
        updateUI();
    }

    private void initializeGridLayout() {
        tileViews = new TextView[4][4];
        cellBackgrounds = new View[4][4];

        gridLayout.removeAllViews();
        gridLayout.setRowCount(4);
        gridLayout.setColumnCount(4);

        int screenSize = Resources.getSystem().getDisplayMetrics().widthPixels;
        int padding = 32;
        int gap = 8;
        int totalGap = gap * 5;
        int cellSize = (screenSize - padding - totalGap) / 4;

        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = cellSize;
        params.height = cellSize;
        params.setMargins(gap, gap, gap, gap);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                View cellBackground = new View(this);
                cellBackground.setBackgroundResource(R.drawable.empty_cell_background);
                GridLayout.LayoutParams bgParams = new GridLayout.LayoutParams();
                bgParams.width = cellSize;
                bgParams.height = cellSize;
                bgParams.setMargins(gap, gap, gap, gap);
                bgParams.rowSpec = GridLayout.spec(i);
                bgParams.columnSpec = GridLayout.spec(j);
                cellBackground.setLayoutParams(bgParams);
                gridLayout.addView(cellBackground);
                cellBackgrounds[i][j] = cellBackground;

                TextView tileView = new TextView(this);
                tileView.setText("");
                tileView.setTextSize(24);
                tileView.setTextColor(Color.parseColor("#776e65"));
                tileView.setGravity(android.view.Gravity.CENTER);

                GradientDrawable drawable = new GradientDrawable();
                drawable.setCornerRadius(6);
                tileView.setBackground(drawable);

                GridLayout.LayoutParams tileParams = new GridLayout.LayoutParams();
                tileParams.width = cellSize;
                tileParams.height = cellSize;
                tileParams.setMargins(gap, gap, gap, gap);
                tileParams.rowSpec = GridLayout.spec(i);
                tileParams.columnSpec = GridLayout.spec(j);
                tileView.setLayoutParams(tileParams);
                gridLayout.addView(tileView);
                tileViews[i][j] = tileView;
            }
        }
    }

    private void startNewGame() {
        gameGrid.newGame();
        gameOverlay.setVisibility(View.GONE);
        showingWinMessage = false;
        updateUI();
    }

    private void updateUI() {
        Tile[][] grid = gameGrid.getGrid();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                Tile tile = grid[i][j];
                TextView tileView = tileViews[i][j];

                if (tile != null) {
                    tileView.setText(String.valueOf(tile.getValue()));
                    tileView.setVisibility(View.VISIBLE);
                    setTileAppearance(tileView, tile.getValue());
                } else {
                    tileView.setText("");
                    tileView.setVisibility(View.INVISIBLE);
                }
            }
        }

        scoreText.setText(String.valueOf(gameGrid.getScore()));
        bestText.setText(String.valueOf(gameGrid.getBestScore()));

        if (gameGrid.isGameOver() && !showingWinMessage) {
            overlayMessage.setText(R.string.game_over);
            tryAgainButton.setText(R.string.try_again);
            gameOverlay.setVisibility(View.VISIBLE);
        } else if (gameGrid.isGameWon() && !showingWinMessage) {
            overlayMessage.setText(R.string.you_won);
            tryAgainButton.setText(R.string.continue_game);
            gameOverlay.setVisibility(View.VISIBLE);
            showingWinMessage = true;
        }
    }

    private void setTileAppearance(TextView tileView, int value) {
        int backgroundColor;
        int textColor;

        switch (value) {
            case 2:
                backgroundColor = Color.parseColor("#eee4da");
                textColor = Color.parseColor("#776e65");
                break;
            case 4:
                backgroundColor = Color.parseColor("#ede0c8");
                textColor = Color.parseColor("#776e65");
                break;
            case 8:
                backgroundColor = Color.parseColor("#f2b179");
                textColor = Color.parseColor("#f9f6f2");
                break;
            case 16:
                backgroundColor = Color.parseColor("#f59563");
                textColor = Color.parseColor("#f9f6f2");
                break;
            case 32:
                backgroundColor = Color.parseColor("#f67c5f");
                textColor = Color.parseColor("#f9f6f2");
                break;
            case 64:
                backgroundColor = Color.parseColor("#f65e3b");
                textColor = Color.parseColor("#f9f6f2");
                break;
            case 128:
                backgroundColor = Color.parseColor("#edcf72");
                textColor = Color.parseColor("#f9f6f2");
                tileView.setTextSize(22);
                break;
            case 256:
                backgroundColor = Color.parseColor("#edcc61");
                textColor = Color.parseColor("#f9f6f2");
                tileView.setTextSize(22);
                break;
            case 512:
                backgroundColor = Color.parseColor("#edc850");
                textColor = Color.parseColor("#f9f6f2");
                tileView.setTextSize(22);
                break;
            case 1024:
                backgroundColor = Color.parseColor("#edc53f");
                textColor = Color.parseColor("#f9f6f2");
                tileView.setTextSize(18);
                break;
            case 2048:
                backgroundColor = Color.parseColor("#edc22e");
                textColor = Color.parseColor("#f9f6f2");
                tileView.setTextSize(18);
                break;
            default:
                backgroundColor = Color.parseColor("#3c3a32");
                textColor = Color.parseColor("#f9f6f2");
                tileView.setTextSize(18);
                break;
        }

        GradientDrawable drawable = (GradientDrawable) tileView.getBackground();
        drawable.setColor(backgroundColor);
        tileView.setTextColor(textColor);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return gestureDetector.onTouchEvent(event);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        super.dispatchTouchEvent(ev);
        return gestureDetector.onTouchEvent(ev);
    }

    private class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private static final int SWIPE_THRESHOLD = 100;
        private static final int SWIPE_VELOCITY_THRESHOLD = 100;

        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            float diffX = e2.getX() - e1.getX();
            float diffY = e2.getY() - e1.getY();

            if (Math.abs(diffX) > Math.abs(diffY)) {
                if (Math.abs(diffX) > SWIPE_THRESHOLD && Math.abs(velocityX) > SWIPE_VELOCITY_THRESHOLD) {
                    if (diffX > 0) {
                        if (gameGrid.moveRight()) {
                            updateUI();
                        }
                    } else {
                        if (gameGrid.moveLeft()) {
                            updateUI();
                        }
                    }
                    return true;
                }
            } else {
                if (Math.abs(diffY) > SWIPE_THRESHOLD && Math.abs(velocityY) > SWIPE_VELOCITY_THRESHOLD) {
                    if (diffY > 0) {
                        if (gameGrid.moveDown()) {
                            updateUI();
                        }
                    } else {
                        if (gameGrid.moveUp()) {
                            updateUI();
                        }
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
