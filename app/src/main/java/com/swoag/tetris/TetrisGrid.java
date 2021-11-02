package com.swoag.tetris;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.constraintlayout.solver.widgets.Rectangle;
import androidx.core.content.res.ResourcesCompat;

import com.squareup.picasso.Picasso;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Random;


public class TetrisGrid extends View {
    int globalIncrement = 0;
    int moveY = 0;
    int moveX = 0;
    int mH;
    int mW;
    int hints = 0;
    int newText = 0;
    int newShape = 0;
    int bounce = 0;
    int lightRay = 0;
    int moveUp = 0;
    int moveDown = 0;
    int powerX = 0;
    double angle = 9;
    boolean isUp = true;
    int bonusAnimateCount = 0;
    boolean isBonusRows = false;
    int boxDimension = 40;
    int font = 0;
    int radiusX = boxDimension;
    boolean powerTimerPosted = false;
    Button time_stop = new Button(getContext());

    int bonusAnimateX = 0;
    boolean fontSmaller = false;
    boolean setCoord = false;
    boolean downSwipe = false;
    boolean activateTimeStop = false;
    boolean isInitialized = false;
    boolean activateColumnMadness = false;
    boolean activateScoreBoost = false;
    int whichBounce = 0;
    int randomAnimate = 0;
    boolean draw = false;
    boolean isNegX = false;
    boolean startBouncingDown = false;
    boolean bounceIsOver = false;
    boolean isShaking = false;
    int score = 0;
    int rectWidth = 0;
    int shaking = 0;
    int whereArrayisH = 0;
    int whereArrayisV = 0;
    int ROWS;
    double moveFactor;
    RectF boom = new RectF();
    int COLUMNS;
    int delay = 0;
    int howManyNumberOfTimes = 0;
    int delay2 = 0;
    int level = 0;
    int letterMation = 0;
    int powerStopDone = 0;
    double endsH;
    double endsV;
    boolean allTheWayDown = false;
    boolean onlyOnce = false;
    boolean isGameOver = false;
    boolean isLevelUp = false;
    boolean isDropShape = true;
    ImageView imageView = getRootView().findViewById(R.id.unlit_light_bulb);
    String numberKey = "numberKey";
    String mypreference = "mypreference";
    SharedPreferences sharedPref = getContext().getSharedPreferences(mypreference,
            Context.MODE_PRIVATE);
    int highscore = sharedPref.getInt(numberKey, score);
    SharedPreferences.Editor editor = sharedPref.edit();
    int boxDimensionH;
    private final float mScale = getResources().getDisplayMetrics().density;
    Paint mGridPaint;
    Paint mAnimatePaint;
    Paint mTextPaint;
    Random random;
    Paint mSquarePaint;
    Paint mSquarePaint2;
    Paint mPowerPaint;
    private GestureDetector gestureDetector;
    int[][] grid = new int[ROWS][COLUMNS];
    int[][] grid2 = new int[ROWS][COLUMNS];
    int[][] square = new int[4][4];
    int[][] zig_zagHLeft = new int[4][4];
    int[][] zig_zagHRight = new int[4][4];
    int[][] zig_zagVLeft = new int[4][4];
    int[][] zig_zagVRight = new int[4][4];
    int[][] stickV = new int[4][4];
    int[][] stickH = new int[4][4];
    int[] rowsDestroyed = new int[ROWS];
    int[][] tUp = new int[4][4];
    int[][] tLeft = new int[4][4];
    int[][] tDown = new int[4][4];
    int[][] tRight = new int[4][4];
    int[][] lUp = new int[4][4];
    int[][] lLeft = new int[4][4];
    int[][] l = new int[4][4];
    int[][] lRight = new int[4][4];
    int[][] mirroredlUp = new int[4][4];
    int[][] mirroredlLeft = new int[4][4];
    int[][] mirroredl = new int[4][4];
    int[][] mirroredlRight = new int[4][4];
    boolean[] powerPressed = new boolean[9];
    int whichPowerDidYouChoose = 0;

    ImageView iv;

    enum Type {
        ZIG_ZAGHRight, ZIG_ZAGHLeft, ZIG_ZAGVLEFT, ZIG_ZAGVRIGHT, STICKH, STICKV, SQUARE, NONE, TUp, TLeft, TDown, TRight, lUp, lLeft, l, lRight, mirroredlUp, mirroredlleft, mirroredl, mirroredlRight;
    }

    Type currentShape;
    Type currentShape2;
    Type currentShape3;
    Type currentShape4;
    private Handler mHandler;
    Path power = new Path();

    private abstract class LevelAnimation {
        Point[] anim;
        int numberOfTimes = 0;

        public LevelAnimation() {
            anim = new Point[8];
        }

        abstract void doAnimation();
    }

    private class Level1Animation extends LevelAnimation {
        int moveX = boxDimension * 3;
        int moveY = 0;
        int destinationX = boxDimension;
        int destinationY = boxDimension * 15;

        void doAnimation() {
            moveY += (mH / 150);
            numberOfTimes += 1;
            if (moveY >= destinationY) {
                moveX += 50;
                moveY = 0;
                destinationX += 50;
            }
        }

        public Level1Animation() {

        }
    }

    int[] bounceArray = new int[6];
    int[] bonusShapesFalling = new int[5];
    Point[] firstAnimationArray = {
            new Point(0, 0),
            new Point(0, 0),
            new Point(0, 0),
            new Point(0, 0),
            new Point(0, 0),
            new Point(0, 0),
            new Point(0, 0),
            new Point(0, 0),
            new Point(0, 0),
            new Point(0, 0),
    };
    int[] explosionArray = new int[8];
    String[] levelUpArray = new String[8];
    String[] bonusArray = new String[6];
    int[] colorBonusArray = new int[6];

    private class color {
        int shade;

        public color() {
            shade = 0;
        }
    }

    color[][] colorGrid = new color[ROWS][COLUMNS];
    Runnable mDropShape;
    Runnable mAnimation;
    Runnable mAnimate2;
    Runnable mAnimate3;
    Runnable mAnimate4;
    Runnable timeStopTimer;
    Runnable columnMadnessTimer;
    Runnable scoreBoostTimer;
    Runnable bonusAnimation;
    Runnable bounceAnimation;
    Runnable generalTimer;

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);

        mH = h;
        mW = w;
        moveUp = mH;
        /*uY = mH;
        pY = mH;*/
        boxDimension = mW / 22;
        moveDown = (mW/9)*6;
        radiusX = boxDimension*3;
        ROWS = (int) Math.floor(mH / boxDimension) + 4;
        COLUMNS = (int) Math.floor(mW / boxDimension) + 4;
        grid2 = new int[ROWS][COLUMNS];
        colorGrid = new color[ROWS][COLUMNS];
        for (int ii = 0; ii < 5; ii++) {
            bonusShapesFalling[ii] = -(mH / 5) * ii;
        }
        int column = 0;
        int row = 0;
        for (int ii = 0; ii < ROWS * COLUMNS; ii++) {
            colorGrid[row][column] = new color();
            column += 1;
            if (column == COLUMNS) {
                row += 1;
                column = 0;
            }
        }
    }

    public TetrisGrid(Context context) {
        super(context);
        init(context);
    }

    public TetrisGrid(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(context);
    }

    public TetrisGrid(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    void levelUpAnimationResetter() {
        isDropShape = true;
        activateColumnMadness = false;
        activateScoreBoost = false;
        activateTimeStop = false;
        isLevelUp = false;
    }

    void animationOneResetter() {
        mTextPaint.setAlpha(1000);
        explosionArray = new int[8];
    }

    void levelResetter() {
        moveY = 0;
        moveX = 0;
        bounce = 0;
        lightRay = 0;
        powerX = 0;
        isUp = true;
        isDropShape = true;
        globalIncrement = 0;
        letters = 0;
        explosionArray = new int[8];
        newText = 0;
        newShape = 0;
        hints = 0;
        font = 0;
        angle = 9;
        radiusX = boxDimension;
        moveUp = mH;
        moveDown = (mW/9)*6;
        imageView.setImageResource(android.R.color.transparent);
    }


    void powerUpResetter() {
        for (int ii = 2; ii<3; ii++) {
            powerPressed[ii] = false;
        }
        /*for (int ii = 0; ii<3; ii++) {
            powerPressed[ii+3] = false;
        }*/
        rectWidth = 0;
        shaking = 0;
    }

    private final int dp2px(int dp) {
        return (int) ((float) dp * mScale + 0.5f);
    }

    private void init(Context context) {
        COLUMNS = 26;
        ROWS = 42;
        color[][] colorGrid = new color[ROWS][COLUMNS];
        int row = 0;
        int column = 0;
        for (int ii = 0; ii < ROWS * COLUMNS; ii++) {
            colorGrid[row][column] = new color();
            column += 1;
            if (column == COLUMNS) {
                row += 1;
                column = 0;
            }
        }
        random = new Random();
        mHandler = new Handler();
        //currentShape = Type.ZIG_ZAGHLeft;
        grid = new int[ROWS][COLUMNS];
        grid2 = new int[ROWS][COLUMNS];
        onlyOnce = false;
        isGameOver = false;
        level = 0;
        //gestureDetector = new GestureDetector(context, new MyGestureListener());
        rowsDestroyed = new int[ROWS];
        square = new int[][]{{0, 0, 0, 0}, {1, 1, 0, 0}, {1, 1, 0, 0}, {0, 0, 0, 0}};
        zig_zagHLeft = new int[][]{{0, 0, 0, 0}, {1, 1, 0, 0}, {0, 1, 1, 0}, {0, 0, 0, 0}};
        zig_zagHRight = new int[][]{{0, 0, 0, 0}, {0, 1, 1, 0}, {1, 1, 0, 0}, {0, 0, 0, 0}};
        zig_zagVLeft = new int[][]{{1, 0, 0, 0}, {1, 1, 0, 0}, {0, 1, 0, 0}, {0, 0, 0, 0}};
        zig_zagVRight = new int[][]{{0, 1, 0, 0}, {1, 1, 0, 0}, {1, 0, 0, 0}, {0, 0, 0, 0}};
        stickV = new int[][]{{1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}};
        stickH = new int[][]{{1, 1, 1, 1}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        tUp = new int[][]{{1, 1, 1, 0}, {0, 1, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}};
        tLeft = new int[][]{{1, 0, 0, 0}, {1, 1, 0, 0}, {1, 0, 0, 0}, {0, 0, 0, 0}};
        tDown = new int[][]{{0, 0, 0, 0}, {0, 1, 0, 0}, {1, 1, 1, 0}, {0, 0, 0, 0}};
        tRight = new int[][]{{0, 1, 0, 0}, {1, 1, 0, 0}, {0, 1, 0, 0}, {0, 0, 0, 0}};
        lUp = new int[][]{{1, 1, 0, 0}, {0, 1, 0, 0}, {0, 1, 0, 0}, {0, 0, 0, 0}};
        lLeft = new int[][]{{0, 0, 0, 0}, {1, 1, 1, 0}, {1, 0, 0, 0}, {0, 0, 0, 0}};
        l = new int[][]{{1, 0, 0, 0}, {1, 0, 0, 0}, {1, 1, 0, 0}, {0, 0, 0, 0}};
        lRight = new int[][]{{0, 0, 0, 0}, {0, 0, 1, 0}, {1, 1, 1, 0}, {0, 0, 0, 0}};
        mirroredlUp = new int[][]{{1, 1, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}, {0, 0, 0, 0}};
        mirroredlLeft = new int[][]{{0, 0, 0, 0}, {1, 0, 0, 0}, {1, 1, 1, 0}, {0, 0, 0, 0}};
        mirroredl = new int[][]{{0, 1, 0, 0}, {0, 1, 0, 0}, {1, 1, 0, 0}, {0, 0, 0, 0}};
        mirroredlRight = new int[][]{{0, 0, 0, 0}, {1, 1, 1, 0}, {0, 0, 1, 0}, {0, 0, 0, 0}};
        levelUpArray = new String[]{"L", "E", "V", "E", "L", "U", "P", "!"};
        bonusArray = new String[]{"B", "O", "N", "U", "S", "!"};
        colorBonusArray = new int[]{Color.RED, Color.YELLOW, Color.GREEN, Color.CYAN, Color.BLUE, Color.BLACK};
        mGridPaint = new Paint(0);
        mGridPaint.setColor(0x90f8f8f8);
        isDropShape = true;
        powerStopDone = 0;
        mHandler.removeCallbacks(columnMadnessTimer);
        mHandler.removeCallbacks(scoreBoostTimer);
        mHandler.removeCallbacks(timeStopTimer);
        mGridPaint.setAntiAlias(true);
        mGridPaint.setStyle(Paint.Style.STROKE);
        mGridPaint.setStrokeWidth(dp2px(2));
        mGridPaint.setColor(Color.BLACK);
        mGridPaint.setAlpha(255);
        mPowerPaint = new Paint(0);
        mPowerPaint.setColor(0x90f8f8f8);
        mPowerPaint.setAntiAlias(true);
        mPowerPaint.setStyle(Paint.Style.STROKE);
        mPowerPaint.setStrokeWidth(dp2px(2));
        mPowerPaint.setColor(Color.BLACK);
        mPowerPaint.setAlpha(255);
        mAnimatePaint = new Paint(0);
        mAnimatePaint.setColor(0x90f8f8f8);
        mAnimatePaint.setAntiAlias(true);
        mAnimatePaint.setStyle(Paint.Style.STROKE);
        mAnimatePaint.setStrokeWidth(dp2px(2));
        mAnimatePaint.setColor(Color.BLACK);
        mAnimatePaint.setAlpha(255);
        mAnimatePaint.setTextSize(0);
        mTextPaint = new Paint(0);
        mTextPaint.setColor(Color.BLACK);
        mTextPaint.setTextSize(50);
        score = 0;
        mSquarePaint = new Paint(0);
        mSquarePaint.setAntiAlias(true);
        mSquarePaint.setStyle(Paint.Style.FILL);
        mSquarePaint.setMaskFilter(new BlurMaskFilter(dp2px(1), BlurMaskFilter.Blur.NORMAL));
        mSquarePaint2 = new Paint(0);
        mSquarePaint2.setAntiAlias(true);
        mSquarePaint2.setStyle(Paint.Style.FILL);
        mSquarePaint2.setMaskFilter(new BlurMaskFilter(dp2px(1), BlurMaskFilter.Blur.NORMAL));
        moveFactor = 0.01;
        bonusAnimation = new Runnable() {
            @Override
            public void run() {

            }
        };
        /*
        generalTimer = new Runnable() {
            int numberOfTimes = 0;
            int letters = 0;
            int destinationX = boxDimension;
            int destinationY = boxDimension * 15;
            int moveX = boxDimension * 3;
            int moveY = 0;
            int moveUp = 0;
            @Override
            public void run() {
                if (isLevelUp && !isBonusRows) {
                    numberOfTimes += 1;
                    hints += 10;
                    newShape += 10;
                    newText += 10;
                    switch (randomAnimate) {
                        case 1: {
                            moveY += (mH / 150);
                            getLetter(letters, moveX, moveY);
                            if (moveY >= destinationY) {
                                letters += 1;
                                moveX += 50;
                                moveY = 0;
                                destinationX += 50;
                                if (letters == 2) {
                                    destinationX -= 100;
                                    moveX -= 100;
                                }
                            }
                            for (int ii = 0; ii < 8; ii++) {
                                if (letters > ii + 2) {
                                    explosionArray[ii] += 1;
                                }
                            }
                            break;
                        }
                        case 0: {
                            if (moveFactor > 0) {
                                angle += moveFactor;
                            } else if (moveFactor < 0) {
                                angle += moveFactor;
                            }
                            if (((((Math.sin(angle) * radiusX)) - destinationX <= destinationX && moveFactor < 0) || (((destinationX) - ((double) (Math.sin(angle) * radiusX)) <= 6) && moveFactor > 0)) && ((((double) (Math.cos(angle) * radiusY)) >= destinationY + 25.1 && moveFactor < 0) || (((double) (Math.cos(angle) * radiusY)) <= destinationY + 11 && moveFactor > 0))) {
                                letters += 1;
                                destinationX += 40;
                                setCoord = true;
                                angle = 9;
                            }
                            getCoords(letters);
                            break;
                        }
                        case 2: {
                            if (!fontSmaller) {
                                font += 1;
                            }
                            if (fontSmaller) {
                                font -= 1;
                            }
                            if (font == 120) {
                                fontSmaller = true;
                            }
                            if (font == 115 && fontSmaller) {
                                fontSmaller = false;
                            }
                            break;
                        }
                        case 3: {
                            moveUp -= 8;
                            getLocation(letters, moveUp);
                            if (moveUp <= destinationY) {
                                letters += 1;
                                moveUp = mH;
                            }
                        }
                    }
                    if (numberOfTimes == howManyNumberOfTimes) {
                        levelUpAnimationResetter();
                        animationOneResetter();
                        animationThreeResetter();
                    }
                    if ((powerPressed[3]||powerPressed[4]||powerPressed[5]) && whichLevelCluster == 3) {
                        levelUpAnimationResetter();
                        animationOneResetter();
                        animationThreeResetter();
                        powerUpResetter();
                    } if (whichLevelCluster == 2) {
                        imageView.setImageResource(android.R.color.transparent);
                    }
                } else {
                    if ((bonusAnimateCount - 2000) % 500 == 0 && bonusAnimateCount <= 4500) {
                        for (int ii = 0; ii < 6; ii++) {
                            if (whichBounce == ii + 1) {
                                bounceArray[ii] = bounceLetter(bounceArray[ii]);
                            }
                        }
                        if (bounceIsOver) {
                            bounceIsOver = false;
                            startBouncingDown = false;
                        }
                    }
                    if (bonusRows >= 2) {
                        for (int ii = 0; ii < 5; ii++) {
                            bonusShapesFalling[ii] += 50;
                        }
                        bonusAnimateCount += 10;
                        if (bonusAnimateCount >= 10000) {
                            isBonusRows = false;
                        }
                        if (bonusAnimateCount >= 13000) {
                            isLevelUp = false;
                            bonusRows = 0;
                        }
                    }
                    if(powerTimerPosted) {
                        powerStopDone += 1;
                        if (powerStopDone == 1500 && !powerPressed[2]) {
                            isDropShape = true;
                            for (int ii=0; ii<6; ii++) {
                                if (ii != 2) {
                                    powerPressed[ii] = false;
                                }
                            }
                            powerStopDone = 0;
                            powerTimerPosted = false;
                        } else if (powerStopDone == 3000) {
                            powerStopDone = 0;
                            powerTimerPosted = false;
                            for (int ii=0; ii<4; ii++) {
                                powerPressed[ii+2] = false;
                            }

                        }
                        if (isDropShape) {
                            for (int ii = 0; ii<3; ii++) {
                                powerPressed[ii] = false;
                            }
                        }
                    }
                }
            }
        };*/
        mHandler.post(generalTimer);

        mDropShape = new Runnable() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void run() {
                if (ROWS != 0 && !isGameOver) {
                    int numberOfEmpties = 0;
                    int howFast = level*3;
                    int numberOfRows = 0;
                    int[][] shape = new int[4][4];
                    int[][] shape2 = new int[4][4];
                    boolean isVertical = true;
                    shape = getShape(shape, currentShape);
                    shape2 = getArray(grid2, shape2);
                    delay += 1;
                    if (delay >= 37 - howFast && isDropShape) {
                        whereArrayisV += 1;
                        shape2 = getArray(grid2, shape2);
                        checkArray();
                        checkRow();
                        if (!checkCollision(shape, shape2, true)) {
                        /*whereArrayisV -= 1;
                        setShade();
                        allTheWayDown = false;
                        pasteArray(shape,grid2);
                        checkRow();
                        clearArray();
                        whereArrayisV = 0;
                        whereArrayisH = 0;
                        generateShape();*/
                        }
                        delay = 0;
                    }
                    if (delay == 37 - howFast + 1) {
                        delay = 0;
                    }
                    delay2 += 1;
                    if (delay2 == 5) {
                        int rows = 0;
                        int columns = 0;
                        for (int ii = 0; ii < (ROWS - 3); ii++) {
                            for (int iii = 0; iii < COLUMNS - 13; iii++) {
                                if (grid2[rows + 1][columns] == 0 && rows < ROWS - 5) {
                                    numberOfEmpties += 1;
                                }
                                columns += 1;
                            }
                            if (!isGameOver) {
                                if (numberOfEmpties == COLUMNS - 13) {
                                    pasteRow(rows + 1, grid2);
                                    numberOfEmpties = 0;
                                }
                            }
                            rows += 1;
                            columns = 0;
                            numberOfEmpties = 0;
                        }
                        delay2 = 0;
                    }
                    invalidate();
                    mHandler.postDelayed(mDropShape, 20);
                }
            }
        };


        currentShape = generateShape(currentShape);
        currentShape4 = generateShape(currentShape4);
        currentShape2 = generateShape(currentShape2);
        currentShape3 = generateShape(currentShape3);
        invalidate();
    }

    int bounceLetter(int bounce) {
        bounce -= 5;
        if (startBouncingDown) {
            bounce += 10;
        }
        if (bounce == -50) {
            startBouncingDown = true;
        }
        if (startBouncingDown && bounce == 0) {
            bounceIsOver = true;
        }
        return bounce;
    }

    void drawShapeManually(int whichShape, int whereToDrawX, int whereToDrawY, Canvas canvas) {
        if (whichShape == 1) {
            mSquarePaint.setColor(Color.RED);
            mSquarePaint.setAlpha(1000);
            canvas.drawRect(whereToDrawX, whereToDrawY, whereToDrawX + 50, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY, whereToDrawX + 100, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY + 50, whereToDrawX + 100, whereToDrawY + 100, mSquarePaint);
            canvas.drawRect(whereToDrawX + 100, whereToDrawY + 50, whereToDrawX + 150, whereToDrawY + 100, mSquarePaint);
        }
        if (whichShape == 2) {
            mSquarePaint.setColor(Color.GREEN);
            mSquarePaint.setAlpha(1000);
            canvas.drawRect(whereToDrawX, whereToDrawY, whereToDrawX + 50, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX, whereToDrawY + 50, whereToDrawX + 50, whereToDrawY + 100, mSquarePaint);
            canvas.drawRect(whereToDrawX, whereToDrawY + 100, whereToDrawX + 50, whereToDrawY + 150, mSquarePaint);
            canvas.drawRect(whereToDrawX, whereToDrawY + 150, whereToDrawX + 50, whereToDrawY + 200, mSquarePaint);
        }
        if (whichShape == 3) {
            mSquarePaint.setColor(Color.LTGRAY);
            mSquarePaint.setAlpha(1000);
            canvas.drawRect(whereToDrawX, whereToDrawY, whereToDrawX + 50, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY, whereToDrawX + 100, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY + 50, whereToDrawX + 100, whereToDrawY + 100, mSquarePaint);
            canvas.drawRect(whereToDrawX, whereToDrawY + 50, whereToDrawX + 50, whereToDrawY + 100, mSquarePaint);
        }
        if (whichShape == 4) {
            mSquarePaint.setColor(Color.MAGENTA);
            mSquarePaint.setAlpha(1000);
            canvas.drawRect(whereToDrawX, whereToDrawY, whereToDrawX + 50, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY, whereToDrawX + 100, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY + 50, whereToDrawX + 100, whereToDrawY + 100, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY + 100, whereToDrawX + 100, whereToDrawY + 150, mSquarePaint);
        }
        if (whichShape == 5) {
            mSquarePaint.setColor(Color.BLUE);
            mSquarePaint.setAlpha(1000);
            canvas.drawRect(whereToDrawX, whereToDrawY, whereToDrawX + 50, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY, whereToDrawX + 100, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 100, whereToDrawY, whereToDrawX + 150, whereToDrawY + 50, mSquarePaint);
            canvas.drawRect(whereToDrawX + 50, whereToDrawY + 50, whereToDrawX + 100, whereToDrawY + 100, mSquarePaint);
        }
        mSquarePaint.setAlpha(10);
    }

    void getLocation(int letters, int moveUp) {
        if (letters == 0) {
            downArray[4] = moveUp;
        }
        if (letters == 1) {
            downArray[9]= moveUp;
        }
        if (letters == 2) {
            downArray[6] = moveUp;
        }
        if (letters == 3) {
            downArray[7] = moveUp;
        }
        if (letters == 4) {
            downArray[2] = moveUp;
        }
        if (letters == 5) {
            downArray[8] = moveUp;
        }
        if (letters == 6) {
            downArray[3] = moveUp;
        }
        if (letters == 7) {
            downArray[5] = moveUp;
        }
    }

    void getLetter(int letters, int moveX, int moveY) {
        for (int ii = 0; ii < 10; ii++) {
            if (letters == ii) {
                firstAnimationArray[ii].x = moveX;
                firstAnimationArray[ii].y = moveY;
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    void presentGameOver() {
        final Context context;
        context = this.getContext();
        WindowManager.LayoutParams lb = new WindowManager.LayoutParams();
        final Dialog dialog = new Dialog(context);
        //dialog.setContentView(R.layout.activity_main)
        dialog.setContentView(R.layout.tetrisgrid);
        Button dialogButton = dialog.findViewById(R.id.dialogButtonOK);
        //dialogButton.drawableHotspotChanged(mW / 2, mH / 2);
        lb.copyFrom(dialog.getWindow().getAttributes());
        TextView showHighscore = dialog.findViewById(R.id.highscore);
        //      showHighscore.drawableHotspotChanged(mW / 2, mH / 2);
        showHighscore.setText("HIGH SCORE: " + highscore);
        TextView showScore = dialog.findViewById(R.id.score);
        //    showScore.drawableHotspotChanged(mW / 2, mH / 2);
        showScore.setText("SCORE: " + score);
        TextView title = dialog.findViewById(R.id.title);
        title.setTextSize(25);
        //  title.drawableHotspotChanged(mW / 2, mH / 2);
        title.setText("GAME OVER");

        //lb.width = WindowManager.LayoutParams.MATCH_PARENT;
        //lb.height = WindowManager.LayoutParams.MATCH_PARENT;


        dialog.setCanceledOnTouchOutside(false);
        dialogButton.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
                init(context);
            }
        });
        dialog.show();
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.white);
        //dialog.getWindow().setAttributes(lb);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawScore(canvas);
        drawShapes(canvas);
    }

    void explosion(int x, int y, Canvas canvas, int ex1, int passedInDimension) {
        int boxDimension = passedInDimension/2;
        canvas.drawRect(x - ex1, y - ex1, x - ex1 + boxDimension, y - ex1 + boxDimension, mSquarePaint2);
        canvas.drawRect(x + ex1, y - ex1, x + ex1 + boxDimension, y - ex1 + boxDimension, mSquarePaint2);
        canvas.drawRect(x + ex1, y + ex1, x + ex1 + boxDimension, y + ex1 + boxDimension, mSquarePaint2);
        canvas.drawRect(x - ex1, y + ex1, x - ex1 + boxDimension, y + ex1 + boxDimension, mSquarePaint2);
    }
    private float x1, x2;
    private float y1, y2;
    static final int MIN_DISTANCE = 150;
    int[] downArray = new int[8];
    int clearScreen = 0;
    int whichLevelCluster = 0;
    int letters = 0;
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @SuppressLint({"ClickableViewAccessibility", "ResourceType"})
    void drawScore(final Canvas canvas) {
        mTextPaint.setAlpha(1000);
        mHandler.postDelayed(generalTimer, 10);
        drawPower(canvas, (mW / 3) * 2, (mH / 4) * 3, 35, 25, 30);
        if (powerStopDone != 0) {
            int objectFalling = 0;
            int objectAngleFalling = 0;
            int objectFalling2 = 0;
            objectAngleFalling = globalIncrement*7;
            objectFalling = globalIncrement*7;
            objectFalling2 = globalIncrement*7;
            if (objectFalling >= mH) {
                objectFalling = 0;
            }
            if (objectFalling2 >= mH) {
                objectFalling2 = 0;
            }
            canvas.save();
            canvas.rotate(objectAngleFalling, (mW / 4) * 3, objectFalling);
            drawPower(canvas, (mW/3)*2, objectFalling, 100, 50, 90);
            canvas.restore();
            if ((objectFalling >= mH / 2 - 7 && objectFalling <= mH / 2 + 7) || objectFalling2 > 0) {
                canvas.save();
                canvas.rotate(objectAngleFalling, (mW / 4) * 3, objectFalling2);
                drawPower(canvas, (mW/3)*2, objectFalling2, 100, 50, 90);
                canvas.restore();
            }
        }
        if (isLevelUp) {
            globalIncrement += 1;
            int numberOfTimes = globalIncrement;
            int boxDimension = mW/9;
            moveX = boxDimension;
            mTextPaint.setTextSize(mW / 9);
            int destinationY = boxDimension * 6;
            int destinationX = boxDimension;
            if (randomAnimate == 1) {
                moveY += (mH / 50);
                if (moveY > destinationY) {
                    letters += 1;
                    moveY = 0;
                    moveX += (boxDimension);
                }
                    if (letters == 1) {
                        moveX += boxDimension;
                    }
                    if (letters == 2) {
                        moveX -= 100;
                    }
                for (int ii = 0; ii < 8; ii++) {
                    if (letters > ii + 2) {
                        explosionArray[ii] += 1;
                    }
                }
                if (letters >= 0) {
                    mSquarePaint2.setColor(Color.GREEN);
                    for (int ii = 0; ii < 4; ii++) {
                        if (letters <= ii + 2) {
                            if (letters>0){
                                canvas.drawRect(boxDimension+(ii * (boxDimension)), destinationY - (boxDimension),  boxDimension + ((ii+1) * boxDimension), destinationY, mSquarePaint2);
                            } else {
                                canvas.drawRect(moveX + (ii * (boxDimension)), moveY - (boxDimension), moveX + ((ii+1) * (boxDimension)), moveY, mSquarePaint2);
                            }
                        } else {
                            explosion(boxDimension+(boxDimension) * ii, destinationY-boxDimension, canvas, explosionArray[ii], boxDimension);
                        }
                    }
                }

                if (letters >= 1) {
                    mSquarePaint2.setColor(Color.BLUE);
                    for (int ii = 0; ii < 3; ii++) {
                        if (ii + 6 != 7) {
                            if (letters <= ii + 6) {
                                if (letters > 1) {
                                    canvas.drawRect(((ii + 5) * (boxDimension)), destinationY - (boxDimension), ((ii + 6) * (boxDimension)), destinationY, mSquarePaint2);
                                } else {
                                    canvas.drawRect(moveX + ((ii + 3) * (boxDimension)), moveY - (boxDimension), moveX + ((ii + 4) * (boxDimension)), moveY, mSquarePaint2);
                                }
                            } else {
                                explosion((boxDimension) * (ii + 5), destinationY, canvas, explosionArray[ii + 5], boxDimension);
                            }
                        } else {
                            if (letters <= 7) {
                                if (letters > 1) {
                                    canvas.drawRect((6 * (boxDimension)), destinationY - (boxDimension), 7 * boxDimension, destinationY, mSquarePaint2);
                                    canvas.drawRect((6 * (boxDimension)), destinationY - ((boxDimension) * 2), 7 * boxDimension, destinationY - boxDimension, mSquarePaint2);
                                } else {
                                    canvas.drawRect(moveX + (4 * boxDimension), moveY - boxDimension, moveX + 5*boxDimension, moveY, mSquarePaint2);
                                    canvas.drawRect(moveX + (4 * boxDimension), moveY - (boxDimension * 2), moveX + 5*boxDimension, moveY - boxDimension, mSquarePaint2);
                                }
                            } else {
                                explosion((boxDimension) * (ii + 4), destinationY, canvas, explosionArray[6], boxDimension);
                                explosion((boxDimension) * (ii + 4), destinationY, canvas, explosionArray[7], boxDimension);
                            }
                        }
                    }
                }
                for (int ii = 0; ii < 8; ii++) {
                    if (letters >= ii + 2) {
                        if (letters > ii + 2) {
                            canvas.drawText(levelUpArray[ii], (float)((boxDimension) * (ii+1)), (float) destinationY, mTextPaint);
                        } else {
                            canvas.drawText(levelUpArray[ii], (float) ((boxDimension) * (ii+1)), (float) moveY, mTextPaint);
                        }
                    }
                }
                //canvas.drawText("R", (float)(Math.sin(angle) * radius), (float)Math.cos(angle) * radius, mTextPaint);
            } else if (randomAnimate == 0) {

                    angle -= 0.03;
                if (angle <= 8) {
                    letters += 1;
                    radiusX += boxDimension;
                    angle = 9;
                }
                for (int ii = 0; ii < 8; ii++) {
                     if (letters >= ii) {
                         if (letters > ii) {
                             canvas.drawText(levelUpArray[ii], destinationX + (ii*boxDimension), destinationY, mTextPaint);
                         } else {
                             canvas.drawText(levelUpArray[ii], (int) (Math.sin(angle) * radiusX), (int) (Math.cos(angle) * radiusX) + destinationY, mTextPaint);
                         }
                    }
                }
            } else if (randomAnimate == 2) {
                if (!fontSmaller) {
                    font += 1;
                }
                if (fontSmaller) {
                    font -= 1;
                }
                if (font == 170) {
                    fontSmaller = true;
                }
                if (font == 165 && fontSmaller) {
                    fontSmaller = false;
                }
                mTextPaint.setTextSize(font);
                canvas.drawText("LEVEL UP!", destinationX, destinationY, mTextPaint);
            } else if (randomAnimate == 3) {
                moveUp -= 30;
                if (letters > 0) {
                    moveDown += 30;
                }
                if (moveUp <= destinationY) {
                    letters += 1;
                    moveUp = mH;
                    moveDown = destinationY;
                }
                for (int ii = 0; ii < 8; ii++) {
                    if (letters >= ii) {
                        if (letters > ii) {
                            canvas.drawText(levelUpArray[ii], (float) destinationX + 10 + (boxDimension * ii), (float) destinationY, mTextPaint);
                        } else {
                            canvas.drawText(levelUpArray[ii], (float) destinationX + 10 + (boxDimension * ii), (float) moveUp, mTextPaint);
                        }
                        if (clearScreen == 0) {
                            if (letters > ii+1) {
                                drawAnimate(destinationX+10+(boxDimension*ii),mH+50, canvas);
                            } else if (letters > ii) {
                                drawAnimate(destinationX + 10 + (boxDimension*ii), moveDown, canvas);
                            } else {
                                drawAnimate(destinationX + 10 + (boxDimension * ii), moveUp, canvas);
                            }
                        }
                    }
                }
                /*if (clearScreen > 0) {
                    int distanceBetweenLetters = 65;
                    for (int ii = 0; ii<8; ii++) {
                        drawAnimateOpposite(destinationX + 10 + (distanceBetweenLetters+ii), (float) clearScreen - distanceBetweenLetters, canvas);
                    }
                }*/
            }
            if (bonusShapesFalling[0] >= 1) {
                if (bonusAnimateCount < 2000) {
                    for (int ii = 0; ii > 5; ii++) {
                        if (bonusShapesFalling[ii] >= mH) {
                            bonusShapesFalling[ii] = ii * 4;
                        }
                    }
                }
                if (bonusAnimateCount < 2000) {
                    for (int ii = 0; ii < 5; ii++) {
                        int howMuch = 0;
                        if (ii == 0) {
                            howMuch = 100;
                        }
                        if (ii == 1) {
                            howMuch = 200;
                        }
                        if (ii == 2) {
                            howMuch = 100;
                        }
                        if (ii == 3) {
                            howMuch = 150;
                        }
                        if (ii == 4) {
                            howMuch = 100;
                        }
                        if (bonusShapesFalling[ii] >= mH - howMuch && bonusShapesFalling[ii] < mH) {
                            drawBonusShapes(canvas, ii + 1, bonusShapesFalling[ii]);
                        }
                    }
                }


                for (int ii = 0; ii < 5; ii++) {
                    for (int ii2 = 0; ii2 < 5; ii2++) {
                        drawShapeManually(ii + 1, bonusAnimateX, bonusShapesFalling[ii], canvas);
                    }
                    bonusAnimateX += (mW / 5);
                }
                bonusAnimateX = 0;
                if (bonusAnimateCount < 10000) {
                    Typeface bold = Typeface.DEFAULT_BOLD;
                    mTextPaint.setTypeface(bold);
                    mTextPaint.setTextSize(150);
                    for (int ii = 0; ii < 6; ii++) {
                        if (bonusAnimateCount >= 2000 + (ii * 500)) {
                            mTextPaint.setColor(colorBonusArray[ii]);
                            canvas.drawText(bonusArray[ii], (mW * (ii * 2) / 12), mH / 2 + bounceArray[ii], mTextPaint);
                            if (bonusAnimateCount == 2000 + (ii * 500)) {
                                whichBounce = ii + 1;
                            }
                        }
                    }
                    bold = Typeface.SANS_SERIF;
                    mTextPaint.setTypeface(bold);
                }
            }
            if (whichLevelCluster == 1 && !isBonusRows) {
                hints += 10;
                RectF rectF = new RectF(hints, 550, hints + 75, 600);
                int middleOfScreen = (mH / 5) * 3 + (mH / 15);
                if (globalIncrement >= 50 && randomAnimate != 3) {
                    if (hints > (mW / 6) * 2) {
                        hints = (mW / 6) * 2;
                    }
                    mAnimatePaint.setTextSize((mH / 40) * 3);
                    mAnimatePaint.setColor(Color.BLACK);
                    imageView = getRootView().findViewById(R.id.unlit_light_bulb);
                    //imageView.setImageResource(R.drawable.lit);
                    imageView.setImageResource(R.drawable.light);
                    canvas.drawText("HINTS!", hints, middleOfScreen, mAnimatePaint);
                    if (globalIncrement == 400) {
                        levelResetter();
                        isLevelUp = false;
                    }
                }
                if (globalIncrement >= 50 && randomAnimate == 3) {
                    if (hints > (mW / 6) * 2) {
                        hints = (mW / 6) * 2;
                    }
                    mAnimatePaint.setTextSize((mH / 40) * 3);
                    mAnimatePaint.setColor(Color.BLACK);
                    imageView = getRootView().findViewById(R.id.unlit_light_bulb);
                    //imageView.setImageResource(R.drawable.lit);
                    imageView.setImageResource(R.drawable.light);
                    canvas.drawText("HINTS!", hints, middleOfScreen, mAnimatePaint);
                }
                if (globalIncrement >= 400) {
                    isLevelUp = false;
                    levelResetter();
                }
            }
            if (whichLevelCluster == 2 && !isBonusRows) {
                if (globalIncrement >= 50) {
                    newText += 1;
                    newShape += 1;
                    if (newText > (mH / 3) * 2) {
                        newText = (mH / 3) * 2;
                    }
                    if (newShape >= (mH / 3) * 2) {
                        newShape = (mH / 3) * 2 - 1;
                    }
                    mTextPaint.setTextSize(mW / 10);
                    canvas.drawText("NEW SHAPE!", mW / 5, newText, mTextPaint);
                    boxDimension = mW / 10;
                    if (level == 2) {
                        mSquarePaint2.setColor(Color.BLUE);

                        canvas.drawRect(mW / 3, newShape - (boxDimension * 2), (mW / 3) + (boxDimension), newShape - (boxDimension), mSquarePaint2);
                        canvas.drawRect((mW / 3) + boxDimension, newShape - (boxDimension * 2), (mW / 3) + (boxDimension * 2), newShape - (boxDimension), mSquarePaint2);
                        canvas.drawRect((mW / 3) + boxDimension, newShape - (boxDimension * 3), (mW / 3) + (boxDimension * 2), newShape - (boxDimension * 2), mSquarePaint2);
                        canvas.drawRect((mW / 3) + (boxDimension * 2), newShape - (boxDimension * 2), (mW / 3) + (boxDimension * 3), newShape - (boxDimension), mSquarePaint2);
                    }
                    if (level == 4) {
                        mSquarePaint2.setColor(Color.MAGENTA);
                        canvas.drawRect((mW / 3), newShape - (boxDimension * 2), (mW / 3) + (boxDimension), newShape - (boxDimension), mSquarePaint2);
                        canvas.drawRect((mW / 3) + (boxDimension), newShape - (boxDimension * 2), (mW / 3) + (boxDimension * 2), newShape - (boxDimension), mSquarePaint2);
                        canvas.drawRect((mW / 3), newShape - (boxDimension * 3), (mW / 3) + (boxDimension), newShape - (boxDimension * 2), mSquarePaint2);
                        canvas.drawRect((mW / 3) + (boxDimension * 2), newShape - (boxDimension * 2), (mW / 3) + (boxDimension * 3), newShape - (boxDimension), mSquarePaint2);

                    }
                    if (level == 6) {
                        mSquarePaint2.setColor(Color.MAGENTA);
                        canvas.drawRect(250, newShape - 150, 325, newShape - 75, mSquarePaint2);
                        canvas.drawRect(325, newShape - 150, 400, newShape - 75, mSquarePaint2);
                        canvas.drawRect(400, newShape - 225, 475, newShape - 150, mSquarePaint2);
                        canvas.drawRect(400, newShape - 150, 475, newShape - 75, mSquarePaint2);
                    }
                    boxDimension = mW / 22;
                }
                if (globalIncrement == 400) {
                    levelResetter();
                    isLevelUp = false;
                }
            }
            if (whichLevelCluster == 3 && !isBonusRows) {
                bounce = 0;
                lightRay += 1;
                powerX += 1;
                if (lightRay < 400) {
                    if (!isShaking) {
                        if (lightRay >= 100) {
                            shaking += 5;
                        }
                        if (lightRay >= 250) {
                            shaking += 5;
                        }
                        if (lightRay >= 340) {
                            shaking += 5;
                        }
                        isShaking = true;

                    } else if (isShaking) {
                        if (lightRay >= 100) {
                            shaking -= 5;
                        }
                        if (lightRay >= 250) {
                            shaking -= 5;
                        }
                        if (lightRay >= 340) {
                            shaking -= 5;
                        }
                        isShaking = false;
                    }
                } else {
                    shaking += 5;
                }
                if (isUp) {
                    bounce += 5;
                    if (bounce == 30) {
                        isUp = false;
                    }
                }
                if (!isUp) {
                    bounce -= 5;
                    if (bounce == -50) {
                        isUp = true;
                    }
                }
                if (lightRay >= 350) {
                    rectWidth += 1;
                    if (rectWidth >= 50) {
                        rectWidth = 49;
                    }
                }
                if (powerX >= 100) {
                    powerX = 99;
                }

                int color;
                mGridPaint.setAlpha(1000);
                mGridPaint.setColor(Color.WHITE);
                mAnimatePaint.setStyle(Paint.Style.FILL);
                mGridPaint.setColor(Color.BLACK);
                if (lightRay < 400) {
                    if (lightRay >= 100) {
                        canvas.save();
                        canvas.rotate(lightRay, mW / 2, mH / 2);
                        color = Color.MAGENTA;
                        mAnimatePaint.setColor(color);
                        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
                        canvas.restore();
                    }
                    if (lightRay >= 150) {
                        canvas.save();
                        canvas.rotate(lightRay + 45, mW / 2, mH / 2);
                        color = Color.RED;
                        mAnimatePaint.setColor(color);
                        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
                        canvas.restore();
                    }
                    if (lightRay >= 200) {
                        canvas.save();
                        canvas.rotate(lightRay + 90, mW / 2, mH / 2);
                        color = Color.YELLOW;
                        mAnimatePaint.setColor(color);
                        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
                        canvas.restore();
                    }
                    if (lightRay >= 250) {
                        canvas.save();
                        canvas.rotate(lightRay + 135, mW / 2, mH / 2);
                        color = Color.GREEN;
                        mAnimatePaint.setColor(color);
                        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
                        canvas.restore();
                    }
                    if (lightRay >= 290) {
                        canvas.save();
                        canvas.rotate(lightRay + 180, mW / 2, mH / 2);
                        color = Color.CYAN;
                        mAnimatePaint.setColor(color);
                        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
                        canvas.restore();
                    }
                    if (lightRay >= 320) {
                        canvas.save();
                        canvas.rotate(lightRay + 225, mW / 2, mH / 2);
                        color = Color.BLUE;
                        mAnimatePaint.setColor(color);
                        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
                        canvas.restore();
                    }
                    if (lightRay >= 340) {
                        canvas.save();
                        canvas.rotate(lightRay + 270, mW / 2, mH / 2);
                        color = Color.MAGENTA;
                        mAnimatePaint.setColor(color);
                        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
                        canvas.restore();
                    }
                    if (lightRay >= 350) {
                        canvas.save();
                        canvas.rotate(lightRay + 315, mW / 2, mH / 2);
                        color = Color.RED;
                        mAnimatePaint.setColor(color);
                        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
                        canvas.restore();
                    }

                    canvas.drawCircle(mW / 2, mH / 2 - shaking, powerX + 100, mAnimatePaint);
                    if (lightRay >= 150) {
                        canvas.drawLine(mW / 2, (mH / 2) - 200 - shaking, mW / 2, (mH / 2) + 200 - shaking, mGridPaint);
                    }
                    if (lightRay >= 250) {
                        canvas.drawLine(mW / 2 - 200, mH / 2 - shaking, mW / 2 + 200, mH / 2 - shaking, mGridPaint);
                    }
                    if (lightRay >= 320) {
                        canvas.drawLine(mW / 2 - 140, (mH / 2) - 140 - shaking, mW / 2 + 140, mH / 2 + 140 - shaking, mGridPaint);
                    }
                    if (lightRay >= 350) {
                        canvas.drawLine(mW / 2 - 140, mH / 2 + 140 - shaking, mW / 2 + 140, mH / 2 - 140 - shaking, mGridPaint);
                    }
                    shaking = 0;
                }
                mTextPaint.setTextSize(powerX + 30);
                if (lightRay >= 400 && shaking < mH) {
                    boom = new RectF(mW / 2 - 200, mH / 2 - 200 - shaking, mW / 2 + 200, mH / 2 + 200 - shaking);
                    canvas.drawArc(boom, 270, 45, true, mAnimatePaint);
                    boom = new RectF(mW / 2 - 200 + shaking, mH / 2 - 200 - shaking, mW / 2 + 200 + shaking, mH / 2 + 200 - shaking);
                    canvas.drawArc(boom, 315, 45, true, mAnimatePaint);
                    boom = new RectF(mW / 2 - 200 + shaking, mH / 2 - 200, mW / 2 + 200 + shaking, mH / 2 + 200);
                    canvas.drawArc(boom, 0, 45, true, mAnimatePaint);
                    boom = new RectF(mW / 2 - 200 + shaking, mH / 2 - 200 + shaking, mW / 2 + 200 + shaking, mH / 2 + 200 + shaking);
                    canvas.drawArc(boom, 45, 45, true, mAnimatePaint);
                    boom = new RectF(mW / 2 - 200, mH / 2 - 200 + shaking, mW / 2 + 200, mH / 2 + 200 + shaking);
                    canvas.drawArc(boom, 90, 45, true, mAnimatePaint);
                    boom = new RectF(mW / 2 - 200 - shaking, mH / 2 - 200 + shaking, mW / 2 + 200 - shaking, mH / 2 + 200 + shaking);
                    canvas.drawArc(boom, 135, 45, true, mAnimatePaint);
                    boom = new RectF(mW / 2 - 200 - shaking, mH / 2 - 200, mW / 2 + 200 - shaking, mH / 2 + 200);
                    canvas.drawArc(boom, 180, 45, true, mAnimatePaint);
                    boom = new RectF(mW / 2 - 200 - shaking, mH / 2 - 200 - shaking, mW / 2 + 200 - shaking, mH / 2 + 200 - shaking);
                    canvas.drawArc(boom, 225, 45, true, mAnimatePaint);

                }
                if (lightRay > 400 && shaking >= 100 && lightRay < 500) {
                    for (int ii = 0; ii < 3; ii++) {
                        if (whichPowerDidYouChoose == ii) {
                            canvas.drawText("?", (mW / 4) * (ii + 1), mH / 2 - bounce, mTextPaint);
                        }
                    }
                }
                if (lightRay >= 500) {
                    activateTimeStop = true;
                    activateScoreBoost = true;
                    activateColumnMadness = true;
                    int textSize = 30;
                    int powerPlacementY = mH/2;
                    if (whichPowerDidYouChoose != 1) {
                        mTextPaint.setTextSize(textSize);
                        mGridPaint.setColor(Color.BLUE);
                        mTextPaint.setColor(Color.BLACK);
                        drawPower(canvas, mW/10, mH/2, 50, 0, 0);
                        int timeStopPlacementX = mW/12;
                        canvas.drawText("TIME STOP", timeStopPlacementX, powerPlacementY- (textSize*2), mTextPaint);
                        canvas.drawText("DURATION:", timeStopPlacementX, powerPlacementY+(textSize*3), mTextPaint);
                        canvas.drawText("15 SECONDS", timeStopPlacementX, powerPlacementY+(textSize*4), mTextPaint);
                    }
                    if (whichPowerDidYouChoose != 2) {
                        mAnimatePaint.setColor(Color.GREEN);
                        mGridPaint.setColor(Color.BLACK);
                        mTextPaint.setTextSize(30);
                        int columnMadnessPlacementX = mW/3;
                        canvas.drawText("COLUMN", columnMadnessPlacementX, powerPlacementY-(textSize*3), mTextPaint);
                        canvas.drawText("MADNESS", columnMadnessPlacementX, powerPlacementY-(textSize*2), mTextPaint);
                        drawPower(canvas, mW/3, mH/2-25, 0, 50, 0);
                        mGridPaint.setColor(Color.RED);
                        canvas.drawText("DURATION:", columnMadnessPlacementX, powerPlacementY+(textSize*3), mTextPaint);
                        canvas.drawText("15 SECONDS", columnMadnessPlacementX, powerPlacementY+(textSize*4), mTextPaint);
                    }
                    if (whichPowerDidYouChoose != 3) {
                        mTextPaint.setTextSize(30);
                        int scoreBoostPlacementX = (mW/4)*3;
                        canvas.drawText("SCORE BOOST", scoreBoostPlacementX, powerPlacementY-(textSize*2), mTextPaint);
                        canvas.drawText("DURATION:", scoreBoostPlacementX, powerPlacementY+(textSize*3), mTextPaint);
                        canvas.drawText("30 SECONDS", scoreBoostPlacementX, powerPlacementY+(textSize*4), mTextPaint);
                        mTextPaint.setColor(Color.RED);
                        drawPower(canvas, (mW/4)*3, mH/2, 50, 0, 45);
                        mTextPaint.setColor(Color.BLACK);
                    }
                }


            }
        }
        RelativeLayout rLayout = getRootView().findViewById(R.id.touchLayout);
        if (!isDropShape && whichPowerDidYouChoose == 0) {
            mTextPaint.setAlpha(10);
        }
        mTextPaint.setTextSize(mH / 23);
        canvas.drawText("LEVEL " + level, boxDimension * 14 - (boxDimension / 3), mH / 16, mTextPaint);
        mTextPaint.setTextSize(mH / 23);
        canvas.drawText("SCORE " + score, boxDimension * 14 - (boxDimension / 3), mH / 8, mTextPaint);
        //canvas.drawText("" + score, (boxDimension * 16) + (boxDimension * (49/50)), 200, mTextPaint);
        rLayout.setOnTouchListener(new OnTouchListener() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public boolean onTouch(View view, MotionEvent event) {
                    switch (event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            System.out.println("Goodbye");
                            x1 = event.getX();
                            y1 = event.getY();
                            break;
                        case MotionEvent.ACTION_UP:
                            System.out.println("Hello");
                            x2 = event.getX();
                            y2 = event.getY();
                            float deltaX = x2 - x1;

                            if (Math.abs(deltaX) > MIN_DISTANCE && !isLevelUp) {
                                // Left to Right swipe action
                                if (x2 > x1) {
                                    onSwipeRight();
                                }

                                // Right to left swipe action
                                else {
                                    onSwipeLeft();
                                }

                            } else {
                                // consider as something else - a screen tap for example
                                if (y2 - y1 >= MIN_DISTANCE && !isLevelUp) {
                                    onSwipeBottom();
                                } else if (y2 == y1 || (y2 - y1 <= 6 && y1 - y2 <= 6 && x2 - x1 <= 6 && x1 - x2 <= 6)) {
                                        if (activateTimeStop && (x1 >= mW / 10 - 50 && x1 <= mW / 10 + 50) && (y1 <= mH / 2 + 50 && y1 >= mH / 2 - 50)) {
                                            whichPowerDidYouChoose = 1;
                                            activateTimeStop = false;
                                            isLevelUp = false;
                                            levelResetter();
                                        }
                                        if (activateColumnMadness && (x1 >= mW / 3 && x1 <= mW / 3 + 200) && (y1 <= mH / 2 + 50 && y1 >= mH / 2 - 50)) {
                                            whichPowerDidYouChoose = 2;
                                            activateColumnMadness = false;
                                            isLevelUp = false;
                                            levelResetter();
                                        }
                                        if (activateScoreBoost && (x1 >= (mW / 4) * 3 && x1 <= (mW / 4) * 3 + 100) && (y1 <= mH / 2 + 50 && y1 >= mH / 2 - 50)) {
                                            whichPowerDidYouChoose = 3;
                                            activateScoreBoost = false;
                                            isLevelUp = false;
                                            levelResetter();
                                        }

                                    if (whichPowerDidYouChoose == 1 && (x1 >= (mW / 3) * 2 - 35 && x1 <= (mW / 3) * 2 + 35) && (y1 <= (mH / 4) * 3 + 35 && y1 >= (mH / 4) * 3 - 35 && !isLevelUp)) {
                                        if (!isLevelUp && !powerTimerPosted) {
                                            isDropShape = false;
                                            powerTimerPosted = true;
                                            break;
                                        }
                                    } else if (whichPowerDidYouChoose == 2 && (x1 >= (mW / 3) * 2 + 30 && x1 <= (mW / 3) * 2 + 130) && (y1 <= (mH / 4) * 3 + 100 && y1 >= (mH / 4) * 3 + 50) && !isLevelUp) {
                                        if (!isLevelUp && !powerTimerPosted) {
                                            powerTimerPosted = true;
                                            break;
                                        }
                                    } else if (whichPowerDidYouChoose == 3 && (x1 >= (mW / 3) * 2 + 25 && x1 <= (mW / 3) * 2 + 95) && (y1 <= (mH / 4) * 3 + 35 && y1 >= (mH / 4) * 3 - 35) && !isLevelUp) {
                                        if (!isLevelUp && !powerTimerPosted) {
                                            powerTimerPosted = true;
                                            break;
                                        }
                                    } else {
                                        turnShape();
                                    }
                                }

                                downSwipe = false;
                            }
                            break;
                    }
                return true;
            }
        });


        /*turnLeft.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                turnShape();
            }
        });
        turnRight.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                turnShape();
            }
        });*/


    }

    void drawBonusShapes(Canvas canvas, int whichShape, int bonusShapesFalling) {
        drawShapeManually(whichShape, 0, bonusShapesFalling - mH, canvas);
        drawShapeManually(whichShape, mW / 5, bonusShapesFalling - mH, canvas);
        drawShapeManually(whichShape, (mW * 2) / 5, bonusShapesFalling - mH, canvas);
        drawShapeManually(whichShape, (mW * 3) / 5, bonusShapesFalling - mH, canvas);
        drawShapeManually(whichShape, (mW * 4) / 5, bonusShapesFalling - mH, canvas);
    }

    void drawRect(int color, Canvas canvas) {
        mAnimatePaint.setColor(color);
        canvas.drawRect((mW / 9) * 4 - rectWidth, -mH / 2, mW / 2 + rectWidth, (mH / 7) * 4, mAnimatePaint);
    }

    void drawPower(Canvas canvas, int x, int y, int radius, int boxDimension, int fontSize) {
        if ((whichPowerDidYouChoose == 1) || (boxDimension == 0 && fontSize == 0)) {
            mGridPaint.setColor(Color.BLUE);
            canvas.drawCircle(x, y, radius, mGridPaint);
            canvas.drawLine(x, y, x, y - radius, mGridPaint);
            canvas.drawLine(x, y, x + (radius / 2), y, mGridPaint);
        }  if (whichPowerDidYouChoose == 2 || radius == 0) {
            mAnimatePaint.setColor(Color.GREEN);
            canvas.drawRect(x, y, x + (boxDimension * 4), y + boxDimension, mAnimatePaint);
            canvas.drawRect(x, y, x + (boxDimension * 4), y + boxDimension, mGridPaint);
            canvas.drawLine(x + boxDimension, y, x + boxDimension, y + boxDimension, mGridPaint);
            canvas.drawLine(x + (boxDimension * 2), y, x + (boxDimension * 2), y + boxDimension, mGridPaint);
            canvas.drawLine(x + (boxDimension * 3), y, x + (boxDimension * 3), y + boxDimension, mGridPaint);
        }  if (whichPowerDidYouChoose == 3|| (fontSize != 0 && boxDimension == 0)) {
            mTextPaint.setColor(Color.RED);
            mGridPaint.setColor(Color.RED);
            mTextPaint.setTextSize(fontSize);
            canvas.drawText("2X", x + (radius / 2), y + (radius / 4), mTextPaint);
            canvas.drawCircle(x + radius, y, radius, mGridPaint);
            mTextPaint.setColor(Color.BLACK);
        }
        mGridPaint.setColor(Color.BLACK);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public void onSwipeRight() {
        int[][] shape = new int[4][4];
        int[][] shape2 = new int[4][4];
        boolean isVertical = false;
        System.out.println("Right");
        clearArray(whereArrayisH, whereArrayisV, grid);
        whereArrayisH += 1;
        checkArray();
        shape = getShape(shape, currentShape);
        shape2 = getArrayRight(grid2, shape2);
        if (!checkCollision(shape, shape2, isVertical)) {
            whereArrayisH -= 1;
        }
        invalidate();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public void onSwipeLeft() {
        int[][] shape = new int[4][4];
        int[][] shape2 = new int[4][4];
        boolean isVertical = false;
        System.out.println("Left");
        clearArray(whereArrayisH, whereArrayisV, grid);
        whereArrayisH -= 1;
        shape = getShape(shape, currentShape);
        checkArray();
        shape2 = getArrayLeft(grid2, shape2);
        if (!checkCollision(shape, shape2, isVertical)) {
            whereArrayisH += 1;
        }
        invalidate();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public void onSwipeBottom() {
        int[][] shape = new int[4][4];
        int[][] shape2 = new int[4][4];
        boolean isVertical = true;
        checkArray();
        shape = getShape(shape, currentShape);
        shape2 = getArray(grid2, shape2);
        clearArray(whereArrayisH, whereArrayisV, grid);
        System.out.println("Bottom");
        while (checkCollision(shape, shape2, isVertical) || whereArrayisV != ROWS - 7) {
            whereArrayisV += 1;
            shape2 = getArray(grid2, shape2);
            if (!checkArray() || !checkCollision(shape, shape2, isVertical)) {
                break;
            }
        }
            /*setShade();
            allTheWayDown = false;
            pasteArray(shape,grid2);
            checkRow();

            clearArray();
            whereArrayisV = 0;
            whereArrayisH = 0;
            generateShape();*/
        invalidate();
    }

    void drawAnimate(int pointX, float pointY, Canvas canvas) {
        mGridPaint.setColor(Color.BLACK);
        mGridPaint.setStrokeWidth(10);
        canvas.drawLine(pointX + 10, pointY - 20, pointX + 30, pointY + 15, mGridPaint);
        canvas.drawLine(pointX + 30, pointY + 15, pointX + 50, pointY - 20, mGridPaint);
        canvas.drawLine(pointX + 10, pointY - 20, pointX + 10, pointY + 50, mGridPaint);
        canvas.drawLine(pointX + 50, pointY - 20, pointX + 50, pointY + 50, mGridPaint);
        canvas.drawLine(pointX + 10, pointY + 50, pointX + 50, pointY + 50, mGridPaint);
        mGridPaint.setStrokeWidth(4);
    }

    void drawAnimateOpposite(int pointX, float pointY, Canvas canvas) {
        mGridPaint.setColor(Color.BLACK);
        mGridPaint.setStrokeWidth(10);
        canvas.drawLine(pointX + 10, pointY - 50, pointX + 50, pointY - 50, mGridPaint);
        canvas.drawLine(pointX + 10, pointY + 20, pointX + 10, pointY - 50, mGridPaint);
        canvas.drawLine(pointX + 50, pointY + 20, pointX + 50, pointY - 50, mGridPaint);
        canvas.drawLine(pointX + 10, pointY + 20, pointX + 30, pointY - 15, mGridPaint);
        canvas.drawLine(pointX + 30, pointY - 15, pointX + 50, pointY + 20, mGridPaint);
        mGridPaint.setStrokeWidth(4);
    }

    void clearArray(int whereArrayisH, int whereArrayisV, int[][] grid) {
        int column = 0;
        int row = 0;
        for (int ii = 0; ii < 16; ii++) {
            grid[row + whereArrayisV][column + 3 + whereArrayisH] = 0;
            column += 1;
            if (column == 4) {
                column = 0;
                row += 1;
            }
        }
    }

    void clearShade(int whereArrayisH, int whereArrayisV) {
        int column = 0;
        int row = 0;
        for (int ii = 0; ii < 16; ii++) {
            colorGrid[row + whereArrayisV][column + 3 + whereArrayisH].shade = 0;
            column += 1;
            if (column == 4) {
                column = 0;
                row += 1;
            }
        }
    }

    int[][] getArrayLeft(int[][] grid, int[][] shape) {
        int row = 0;
        int column = 0;
        for (int ii = 0; ii < 16; ii++) {
            shape[row][column] = grid[row + whereArrayisV][column + 3 + whereArrayisH];
            column += 1;
            if (column == 4) {
                column = 0;
                row += 1;
            }
        }
        return shape;
    }

    int[][] getArrayRight(int[][] grid, int[][] shape) {
        int row = 0;
        int column = 0;
        for (int ii = 0; ii < 16; ii++) {
            shape[row][column] = grid[row + whereArrayisV][column + 3 + whereArrayisH];
            column += 1;
            if (column == 4) {
                column = 0;
                row += 1;
            }
        }
        return shape;
    }

    int[][] getArray(int[][] grid, int[][] shape) {
        int row = 0;
        int column = 0;
        for (int ii = 0; ii < 16; ii++) {
            shape[row][column] = grid[row + whereArrayisV][column + 3 + whereArrayisH];
            column += 1;
            if (column == 4) {
                column = 0;
                row += 1;
            }
        }
        return shape;
    }


    Type generateShape(Type Shape) {
        int shape = 0;
        if (level <= 1) {
            shape = random.nextInt(3);
        }
        if (level > 1) {
            shape = random.nextInt(4);
        }
        if (level > 3) {
            shape = random.nextInt(5);
        }
        if (level > 5) {
            shape = random.nextInt(6);
        }
        //shape = random.nextInt(7);
        if (powerStopDone != 0 && whichPowerDidYouChoose == 2) {
            shape = 2;
            currentShape = Type.STICKV;
            currentShape2 = Type.STICKV;
            currentShape3 = Type.STICKV;
            currentShape4 = Type.STICKV;
        }
        if (shape == 1) {
            Shape = Type.STICKV;
        } else if (shape == 2) {
            Shape = Type.SQUARE;
        } else if (shape == 3) {
            Shape = Type.TUp;
        } else if (shape == 4) {
            Shape = Type.mirroredlUp;
        } else if (shape == 5) {
            Shape = Type.lUp;
        }
        if (shape == 0) {
            shape = random.nextInt(2);
            if (shape == 0) {
                Shape = Type.ZIG_ZAGHLeft;
            }
            if (shape == 1) {
                Shape = Type.ZIG_ZAGHRight;
            }
        }
        Shape = Type.STICKV;
        return Shape;
    }

    int[][] getShape(int[][] shape, Type currentShape) {
        if (currentShape == Type.ZIG_ZAGHLeft) {
            shape = zig_zagHLeft;
        }
        if (currentShape == Type.ZIG_ZAGHRight) {
            shape = zig_zagHRight;
        }
        if (currentShape == Type.ZIG_ZAGVLEFT) {
            shape = zig_zagVLeft;
        }
        if (currentShape == Type.ZIG_ZAGVRIGHT) {
            shape = zig_zagVRight;
        }
        if (currentShape == Type.STICKH) {
            shape = stickH;
        }
        if (currentShape == Type.STICKV) {
            shape = stickV;
        }
        if (currentShape == Type.SQUARE) {
            shape = square;
        }
        if (currentShape == Type.TUp) {
            shape = tUp;
        }
        if (currentShape == Type.TLeft) {
            shape = tLeft;
        }
        if (currentShape == Type.TDown) {
            shape = tDown;
        }
        if (currentShape == Type.TRight) {
            shape = tRight;
        }
        if (currentShape == Type.lUp) {
            shape = lUp;
        }
        if (currentShape == Type.lLeft) {
            shape = lLeft;
        }
        if (currentShape == Type.l) {
            shape = l;
        }
        if (currentShape == Type.lRight) {
            shape = lRight;
        }
        if (currentShape == Type.mirroredlUp) {
            shape = mirroredlUp;
        }
        if (currentShape == Type.mirroredlleft) {
            shape = mirroredlLeft;
        }
        if (currentShape == Type.mirroredl) {
            shape = mirroredl;
        }
        if (currentShape == Type.mirroredlRight) {
            shape = mirroredlRight;
        }
        return shape;
    }

    void turnShape() {
        int[][] compareShape = new int[4][4];
        compareShape = getArray(grid2, compareShape);
        if (currentShape == Type.ZIG_ZAGHLeft) {
            if (compareShape(compareShape, zig_zagVRight)) {
                currentShape = Type.ZIG_ZAGVRIGHT;
            }
        } else if (currentShape == Type.ZIG_ZAGVRIGHT) {
            if (compareShape(compareShape, zig_zagHLeft)) {
                currentShape = Type.ZIG_ZAGHLeft;
            }
        }
        if (currentShape == Type.ZIG_ZAGHRight) {
            if (compareShape(compareShape, zig_zagVLeft)) {
                currentShape = Type.ZIG_ZAGVLEFT;
            }
        } else if (currentShape == Type.ZIG_ZAGVLEFT) {
            if (compareShape(compareShape, zig_zagHRight)) {
                currentShape = Type.ZIG_ZAGHRight;
            }
        }
        if (currentShape == Type.TUp) {
            if (compareShape(compareShape, tLeft)) {
                currentShape = Type.TLeft;
            }
        } else if (currentShape == Type.TLeft) {
            if (compareShape(compareShape, tDown)) {
                currentShape = Type.TDown;
            }
        } else if (currentShape == Type.TDown) {
            if (compareShape(compareShape, tRight)) {
                currentShape = Type.TRight;
            }
        } else if (currentShape == Type.TRight) {
            if (compareShape(compareShape, tUp)) {
                currentShape = Type.TUp;
            }
        }
        if (currentShape == Type.lUp) {
            if (compareShape(compareShape, lLeft)) {
                currentShape = Type.lLeft;
            }
        } else if (currentShape == Type.lLeft) {
            if (compareShape(compareShape, l)) {
                currentShape = Type.l;
            }
        } else if (currentShape == Type.l) {
            if (compareShape(compareShape, lRight)) {
                currentShape = Type.lRight;
            }
        } else if (currentShape == Type.lRight) {
            if (compareShape(compareShape, lUp)) {
                currentShape = Type.lUp;
            }
        }
        if (currentShape == Type.mirroredlUp) {
            if (compareShape(compareShape, mirroredlLeft)) {
                currentShape = Type.mirroredlleft;
            }
        } else if (currentShape == Type.mirroredlleft) {
            if (compareShape(compareShape, mirroredl)) {
                currentShape = Type.mirroredl;
            }
        } else if (currentShape == Type.mirroredl) {
            if (compareShape(compareShape, mirroredlRight)) {
                currentShape = Type.mirroredlRight;
            }
        } else if (currentShape == Type.mirroredlRight) {
            if (compareShape(compareShape, mirroredlUp)) {
                currentShape = Type.mirroredlUp;
            }
        }
        if (currentShape == Type.STICKH) {
            whereArrayisV -= 1;
            whereArrayisH += 1;
            compareShape = getArray(grid2, compareShape);
            if (compareShape(compareShape, stickV)) {
                currentShape = Type.STICKV;
            } else {
                whereArrayisV += 1;
                whereArrayisH -= 1;
            }
        } else if (currentShape == Type.STICKV) {
            whereArrayisV += 1;
            whereArrayisH -= 1;
            if (whereArrayisH < 0) {
                whereArrayisH += 1;
            }
            compareShape = getArray(grid2, compareShape);
            if (compareShape(compareShape, stickH)) {
                currentShape = Type.STICKH;
            } else {
                whereArrayisV -= 1;
                whereArrayisH += 1;
            }
        }
        invalidate();
    }

    void pasteRow(int row, int[][] grid) {
        for (int column = 0; column < COLUMNS - 13; column++) {
            grid[row][column] = grid[row - 1][column];
            colorGrid[row][column].shade = colorGrid[row - 1][column].shade;
            grid[row - 1][column] = 0;
            colorGrid[row - 1][column].shade = 0;
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    boolean checkCollision(int[][] shape, int[][] shape2, boolean isVertical) {
        int row = 0;
        int column = 0;
        int numberOfEmpties = 0;
        boolean result = false;
        for (int ii = 0; ii < 16; ii++) {
            if (shape[row][column] == 1 && shape2[row][column] == 1 && !isVertical) {
                break;
            }
            if (shape[row][column] == 1 && shape2[row][column] == 1 && isVertical) {
                if (whereArrayisV <= 1) {
                    grid2 = new int[ROWS][COLUMNS];
                    grid = new int[ROWS][COLUMNS];
                    colorGrid = new color[ROWS][COLUMNS];
                    int row2 = 0;
                    int column2 = 0;
                    for (int iii = 0; iii < ROWS * COLUMNS; iii++) {
                        colorGrid[row2][column2] = new color();
                        column2 += 1;
                        if (column2 == COLUMNS) {
                            row2 += 1;
                            column2 = 0;
                        }
                    }
                    presentGameOver();
                    score = 0;
                    isGameOver = true;
                    mHandler.removeCallbacks(mDropShape);
                    break;
                }
                whereArrayisV -= 1;
                setShade(currentShape, whereArrayisH, whereArrayisV);
                allTheWayDown = false;
                pasteArray(shape, grid2, whereArrayisH, whereArrayisV);
                checkRow();
                clearArray(whereArrayisH, whereArrayisV, grid);
                whereArrayisV = 0;
                whereArrayisH = 0;
                currentShape = currentShape2;
                currentShape2 = currentShape3;
                currentShape3 = currentShape4;
                clearArray(13, 10, grid2);
                clearArray(13, 15, grid2);
                clearArray(13, 20, grid2);
                clearShade(13, 10);
                clearShade(13, 15);
                clearShade(13, 20);
                currentShape4 = generateShape(currentShape4);
                result = false;
                break;
                /*whereArrayisV -= 1;
            setShade();
            allTheWayDown = false;
            pasteArray(shape,grid2);
            checkRow();
            clearArray();
            whereArrayisV = 0;
            whereArrayisH = 0;
            generateShape();*/
            } else {
                numberOfEmpties += 1;
            }
            column += 1;
            if (column == 4) {
                column = 0;
                row += 1;
            }

        }
        if (numberOfEmpties == 16) {
            result = true;
        }
        return result;
    }

    void checkRow() {
        int row = 0;
        int column = 0;
        int numberOfFilled = 0;
        int bonusRows = 0;
        if (!isLevelUp) {
            for (int ii = 0; ii < (ROWS - 4) * COLUMNS; ii++) {
                if (grid2[row][column] == 1 && column <= 13) {
                    numberOfFilled += 1;
                }
                column += 1;
                if (column == COLUMNS) {
                    column = 0;
                    if (numberOfFilled == COLUMNS - 13) {
                        // pasteRow(row,grid2);
                        rowsDestroyed[row] = 1;
                        for (int ii2 = 0; ii2 < COLUMNS; ii2++) {
                            //grid2[row][ii2] = 0;
                        }
                    }
                    row += 1;
                    numberOfFilled = 0;
                }
            }
            for (int rowRunner = 0; rowRunner < ROWS; rowRunner++) {
                if (rowsDestroyed[rowRunner] == 1) {
                    bonusRows += 1;

                }
            }
            if (bonusRows == 1) {
                rowsDestroyed = new int[ROWS];
                for (int iii = 0; iii < ROWS-3; iii++) {
                    if (rowsDestroyed[iii] == 1) {
                        for(int ii2 = 0; ii2 < COLUMNS-13; ii2++) {
                            grid2[iii][ii2] = 0;
                            colorGrid[iii][ii2].shade = 0;
                        }
                    }

                }
            }
            if (bonusRows >= 1) {
                if (whichPowerDidYouChoose == 3 && powerStopDone != 0) {
                    score += 30;
                } else {
                    score += 15;
                }
                level += 1;
                if (level == 1 || level == 3 || level == 7) {
                    whichLevelCluster = 1;
                }
                if (level == 2 || level == 4 || level == 6) {
                    whichLevelCluster = 2;
                }
                if (level == 5 || level == 8 || level == 9) {
                    whichLevelCluster = 3;
                }

                randomAnimate = 5;
                isLevelUp = true;
                randomAnimate = random.nextInt(4);
                randomAnimate = 3;
                isDropShape = false;
                mSquarePaint.setAlpha(10);
                if (score > highscore) {
                    editor.putInt(numberKey, score);
                    editor.apply();
                    highscore = score;
                }
                // test code commit
                allTheWayDown = true;
                column = 0;
                if (bonusRows >= 2) {
                    System.out.println("2 BOYS! WE DID IT!");
                    isBonusRows = true;
                    randomAnimate = 5;
                    mHandler.post(bonusAnimation);
                }
                bonusRows = 0;
            }
        }
    }

    boolean compareShape(int[][] shape, int[][] shape2) {
        int rows = 0;
        int columns = 0;
        int numberOfEmpties = 0;
        boolean result = false;
        for (int ii = 0; ii < 16; ii++) {
            if (shape[rows][columns] == 1 && shape2[rows][columns] == 1) {
                result = false;
                break;
            }
            numberOfEmpties += 1;
            columns += 1;
            if (columns == 4) {
                rows += 1;
                columns = 0;
            }
        }
        if (numberOfEmpties == 16) {
            result = true;
        }
        return result;
    }

    void setShade(Type currentShape, int whereArrayisH, int whereArrayisV) {
        int row = 0;
        int column = 0;
        int[][] shape = new int[4][4];
        shape = getShape(shape, currentShape);
        for (int ii = 0; ii < 16; ii++) {
            if ((currentShape == Type.ZIG_ZAGHLeft || currentShape == Type.ZIG_ZAGHRight || currentShape == Type.ZIG_ZAGVLEFT || currentShape == Type.ZIG_ZAGVRIGHT) && shape[row][column] == 1) {
                colorGrid[row + whereArrayisV][column + 3 + whereArrayisH].shade = 1;
            }
            if ((currentShape == Type.STICKV || currentShape == Type.STICKH) && shape[row][column] == 1) {
                colorGrid[row + whereArrayisV][column + 3 + whereArrayisH].shade = 2;
            }
            if ((currentShape == Type.SQUARE && shape[row][column] == 1)) {
                colorGrid[row + whereArrayisV][column + 3 + whereArrayisH].shade = 3;
            }
            if ((currentShape == Type.TUp || currentShape == Type.TLeft || currentShape == Type.TDown || currentShape == Type.TRight) && shape[row][column] == 1) {
                colorGrid[row + whereArrayisV][column + 3 + whereArrayisH].shade = 4;
            }
            if ((currentShape == Type.lUp || currentShape == Type.lLeft || currentShape == Type.l || currentShape == Type.lRight) && shape[row][column] == 1) {
                colorGrid[row + whereArrayisV][column + 3 + whereArrayisH].shade = 5;
            }
            if ((currentShape == Type.mirroredlUp || currentShape == Type.mirroredlleft || currentShape == Type.mirroredl || currentShape == Type.mirroredlRight) && shape[row][column] == 1) {
                colorGrid[row + whereArrayisV][column + 3 + whereArrayisH].shade = 6;
            }
            column += 1;
            if (column == 4) {
                row += 1;
                column = 0;
            }
        }
    }

    void pasteArray(int[][] shape, int[][] grid, int whereArrayisH, int whereArrayisV) {
        int column = 0;
        int row = 0;
        for (int ii = 0; ii < 16; ii++) {
            checkArray();
            if (shape[row][column] == 1) {
                grid[row + whereArrayisV][column + 3 + whereArrayisH] = shape[row][column];
            }
            column += 1;
            if (column == 4) {
                column = 0;
                row += 1;
            }
        }

    }

    boolean checkArray() {
        int[][] shape = new int[0][0];
        shape = getShape(shape, currentShape);
        boolean result = true;
        int column = 0;
        int row = 0;
        for (int ii = 0; ii < 16; ii++) {
            if ((column + 3 + whereArrayisH > COLUMNS - 14 && shape[row][column] == 1)) {
                whereArrayisH -= 1;
            }
            if ((column + 3 + whereArrayisH < 0 && shape[row][column] == 1)) {
                whereArrayisH += 1;
            }
            if (row + whereArrayisV >= ROWS - 4 && shape[row][column] == 1) {
                whereArrayisV -= 1;
                result = false;
                setShade(currentShape, whereArrayisH, whereArrayisV);
                allTheWayDown = false;
                pasteArray(shape, grid2, whereArrayisH, whereArrayisV);
                checkRow();
                clearArray(whereArrayisH, whereArrayisV, grid);
                whereArrayisV = 0;
                whereArrayisH = 0;
                currentShape = currentShape2;
                currentShape2 = currentShape3;
                currentShape3 = currentShape4;
                clearArray(13, 10, grid2);
                clearArray(13, 15, grid2);
                clearArray(13, 20, grid2);
                clearShade(13, 10);
                clearShade(13, 15);
                clearShade(13, 20);
                currentShape4 = generateShape(currentShape4);
                break;
            }
            column += 1;
            if (column == 4) {
                column = 0;
                row += 1;
            }
        }
        return result;
    }

    private void drawGrid(Canvas canvas) {
        int[][] shape = new int[4][4];
        int[][] shape2 = new int[4][4];
        checkArray();
        checkRow();
        //shape = getShape(shape);
        //shape2 = getArray(grid2,shape2);
        grid = new int[ROWS][COLUMNS];
        double columns = mW / boxDimension;
        double rows = mH / boxDimension;
        endsH = (mW % boxDimension) / 2;
        endsV = (mH % boxDimension) / 2;
        int numberOfRows = 0;
        int numberOfColumns = 0;
        mGridPaint.setColor(Color.GRAY);
        //mGridPaint.setAlpha(30);
        if (!isLevelUp) {
            for (int ii = 0; ii < ROWS - 3; ii++) {
                mGridPaint.setAlpha(1000);

                if (ii == 0) {
                    canvas.drawLine((int) endsH, (int) endsV, mW - (int) endsH - (boxDimension * 9), (int) endsV, mGridPaint);
                }
                mGridPaint.setAlpha(30);
                if (ii > 0 && ii < ROWS - 4) {
                    canvas.drawLine((int) endsH, ((numberOfRows) * boxDimension) + (int) endsV, mW - (int) endsH - (boxDimension * 9), (numberOfRows * boxDimension) + (int) endsV, mGridPaint);
                }
                mGridPaint.setAlpha(1000);
                if (ii == ROWS - 4) {
                    canvas.drawLine((int) endsH, ((numberOfRows) * boxDimension) + (int) endsV, mW - (int) endsH - (boxDimension * 9), ((numberOfRows) * boxDimension) + (int) endsV, mGridPaint);
                }
                mGridPaint.setAlpha(30);
                //mGridPaint.setAlpha(1000);
                numberOfRows += 1;
            }
            for (int iii = 0; iii < COLUMNS - 9; iii++) {
                mGridPaint.setAlpha(1000);
                if (iii == 2) {
                    canvas.drawLine((int) endsH, (int) endsV, (int) endsH, mH - (int) endsV, mGridPaint);
                    numberOfColumns = 0;
                }

                mGridPaint.setAlpha(30);
                if (iii > 2 && iii < COLUMNS - 11) {
                    canvas.drawLine(((numberOfColumns) * boxDimension) + (int) endsH, (int) endsV, (numberOfColumns * boxDimension) + (int) endsH, mH - (int) endsV, mGridPaint);
                }
                mGridPaint.setAlpha(1000);
                if (iii == COLUMNS - 10) {
                    canvas.drawLine(((numberOfColumns - 1) * boxDimension) + (int) endsH, (int) endsV, ((numberOfColumns - 1) * boxDimension) + (int) endsH, mH - (int) endsV, mGridPaint);
                }
                mGridPaint.setAlpha(30);
                numberOfColumns += 1;
            }
            mGridPaint.setAlpha(1000);
            if (level > 0) {
                canvas.drawLine(boxDimension * 14, boxDimension * 8, boxDimension * 22, boxDimension * 8, mGridPaint);
                canvas.drawLine(boxDimension * 14, boxDimension * 8, boxDimension * 14, boxDimension * 27, mGridPaint);
                canvas.drawLine(boxDimension * 14, boxDimension * 27, boxDimension * 22, boxDimension * 27, mGridPaint);
                canvas.drawLine(boxDimension * 22, boxDimension * 8, boxDimension * 22, boxDimension * 27, mGridPaint);
                mTextPaint.setTextSize(45);

                canvas.drawText("NEXT UP", boxDimension * 15, boxDimension * 9 + (boxDimension / 3), mTextPaint);
            }
            mTextPaint.setTextSize(70);
        }
    }

    private void drawShapes(Canvas canvas) {
        int[][] shape = new int[4][4];
        int[][] shape2 = new int[4][4];
        int[][] shape3 = new int[4][4];
        //shape = getShape(shape);
        checkArray();
        if (!onlyOnce) {
            mHandler.post(mDropShape);
            onlyOnce = true;
        }
        //shape2 = getArray(grid2,shape2);
        grid = new int[ROWS][COLUMNS];
        shape = getShape(shape, currentShape2);
        shape2 = getShape(shape, currentShape3);
        shape3 = getShape(shape, currentShape4);
        if (level > 0) {
            pasteArray(shape, grid2, 13, 10);
            setShade(currentShape2, 13, 10);
        }
        if (level > 2) {
            pasteArray(shape2, grid2, 13, 15);
            setShade(currentShape3, 13, 15);
        }
        if (level > 6) {
            pasteArray(shape3, grid2, 13, 20);
            setShade(currentShape4, 13, 20);
        }
        endsH = (mW % boxDimension) / 2;
        endsV = (mH % boxDimension) / 2;
        /*if(!checkCollision(shape,shape2)) {
            whereArrayisV -= 1;
            setShade();
            allTheWayDown = false;
            pasteArray(shape,grid2);
            checkRow();
            clearArray();
            whereArrayisV = 0;
            whereArrayisH = 0;
            generateShape();
        }*/
        if (currentShape == Type.ZIG_ZAGHLeft) {
            pasteArray(zig_zagHLeft, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.ZIG_ZAGHRight) {
            pasteArray(zig_zagHRight, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.ZIG_ZAGVLEFT) {
            pasteArray(zig_zagVLeft, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.ZIG_ZAGVRIGHT) {
            pasteArray(zig_zagVRight, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.STICKH) {
            pasteArray(stickH, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.STICKV) {
            pasteArray(stickV, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.SQUARE) {
            pasteArray(square, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.TUp) {
            pasteArray(tUp, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.TLeft) {
            pasteArray(tLeft, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.TDown) {
            pasteArray(tDown, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.TRight) {
            pasteArray(tRight, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.lUp) {
            pasteArray(lUp, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.lLeft) {
            pasteArray(lLeft, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.l) {
            pasteArray(l, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.lRight) {
            pasteArray(lRight, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.mirroredlUp) {
            pasteArray(mirroredlUp, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.mirroredlleft) {
            pasteArray(mirroredlLeft, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.mirroredl) {
            pasteArray(mirroredl, grid, whereArrayisH, whereArrayisV);
        }
        if (currentShape == Type.mirroredlRight) {
            pasteArray(mirroredlRight, grid, whereArrayisH, whereArrayisV);
        }

        int row = 0;
        if (!isLevelUp || isBonusRows) {
            for (int column = 0; row * column < ((ROWS) * (COLUMNS)); column++) {
                if (column == COLUMNS) {
                    row += 1;
                    column = 0;
                }
                if (row == ROWS - 3) {
                    break;
                }
                if (currentShape == Type.ZIG_ZAGHLeft || currentShape == Type.ZIG_ZAGHRight || currentShape == Type.ZIG_ZAGVLEFT || currentShape == Type.ZIG_ZAGVRIGHT) {
                    mSquarePaint.setColor(Color.RED);
                }
                if (currentShape == Type.STICKH || currentShape == Type.STICKV) {
                    mSquarePaint.setColor(Color.GREEN);
                }
                if (currentShape == Type.SQUARE) {
                    mSquarePaint.setColor(Color.LTGRAY);
                }
                if (currentShape == Type.TUp || currentShape == Type.TLeft || currentShape == Type.TRight || currentShape == Type.TDown) {
                    mSquarePaint.setColor(Color.BLUE);
                }
                if (currentShape == Type.lUp || currentShape == Type.lLeft || currentShape == Type.lRight || currentShape == Type.l || currentShape == Type.mirroredlUp || currentShape == Type.mirroredlleft || currentShape == Type.mirroredlRight || currentShape == Type.mirroredl) {
                    mSquarePaint.setColor(Color.MAGENTA);
                }

                if (grid[row][column] == 1) {
                    canvas.drawRect((column * boxDimension) + (int) endsH, (row * boxDimension) + (int) endsV, ((column + 1) * boxDimension) + (int) endsH, ((row + 1) * boxDimension) + (int) endsV, mSquarePaint);

                }
                if (grid2[row][column] == 1) {
                    if (colorGrid[row][column].shade == 1) {
                        mSquarePaint.setColor(Color.RED);
                    }
                    if (colorGrid[row][column].shade == 2) {
                        mSquarePaint.setColor(Color.GREEN);
                    }
                    if (colorGrid[row][column].shade == 3) {
                        mSquarePaint.setColor(Color.LTGRAY);
                    }
                    if (colorGrid[row][column].shade == 4) {
                        mSquarePaint.setColor(Color.BLUE);
                    }
                    if (colorGrid[row][column].shade == 5 || colorGrid[row][column].shade == 6) {
                        mSquarePaint.setColor(Color.MAGENTA);
                    }
                    canvas.drawRect((column * boxDimension) + (int) endsH, (row * boxDimension) + (int) endsV, ((column + 1) * boxDimension) + (int) endsH, ((row + 1) * boxDimension) + (int) endsV, mSquarePaint);

                }

            }
        }

        drawGrid(canvas);
    }
}



