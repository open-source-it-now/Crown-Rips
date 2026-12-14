.class public final Lq2/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ll2/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq2/b$a;
    }
.end annotation


# static fields
.field public static final f:Lq2/b$a;

.field private static final g:Ljava/lang/Class;


# instance fields
.field private final a:Ll2/b;

.field private b:LE2/a;

.field private final c:Z

.field private d:LG2/d;

.field private final e:LG2/d$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq2/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq2/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq2/b;->f:Lq2/b$a;

    .line 8
    .line 9
    const-class v0, Lq2/b;

    .line 10
    .line 11
    sput-object v0, Lq2/b;->g:Ljava/lang/Class;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ll2/b;LE2/a;Z)V
    .locals 1

    .line 1
    const-string v0, "bitmapFrameCache"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "animatedDrawableBackend"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lq2/b;->a:Ll2/b;

    .line 15
    .line 16
    iput-object p2, p0, Lq2/b;->b:LE2/a;

    .line 17
    .line 18
    iput-boolean p3, p0, Lq2/b;->c:Z

    .line 19
    .line 20
    new-instance p1, Lq2/b$b;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lq2/b$b;-><init>(Lq2/b;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lq2/b;->e:LG2/d$b;

    .line 26
    .line 27
    new-instance p2, LG2/d;

    .line 28
    .line 29
    iget-object v0, p0, Lq2/b;->b:LE2/a;

    .line 30
    .line 31
    invoke-direct {p2, v0, p3, p1}, LG2/d;-><init>(LE2/a;ZLG2/d$b;)V

    .line 32
    .line 33
    .line 34
    iput-object p2, p0, Lq2/b;->d:LG2/d;

    .line 35
    .line 36
    return-void
.end method

.method public static final synthetic b(Lq2/b;)Ll2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lq2/b;->a:Ll2/b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(ILandroid/graphics/Bitmap;)Z
    .locals 1

    .line 1
    const-string v0, "targetBitmap"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object p0, p0, Lq2/b;->d:LG2/d;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, LG2/d;->h(ILandroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :catch_0
    move-exception p0

    .line 14
    sget-object p2, Lq2/b;->g:Ljava/lang/Class;

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v0, "Rendering of frame unsuccessful. Frame number: %d"

    .line 25
    .line 26
    invoke-static {p2, p0, v0, p1}, LJ1/a;->i(Ljava/lang/Class;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public c()I
    .locals 0

    .line 1
    iget-object p0, p0, Lq2/b;->b:LE2/a;

    .line 2
    .line 3
    invoke-interface {p0}, LE2/a;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public d(Landroid/graphics/Rect;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lq2/b;->b:LE2/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE2/a;->g(Landroid/graphics/Rect;)LE2/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "forNewBounds(...)"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq2/b;->b:LE2/a;

    .line 13
    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    iput-object p1, p0, Lq2/b;->b:LE2/a;

    .line 17
    .line 18
    new-instance v0, LG2/d;

    .line 19
    .line 20
    iget-boolean v1, p0, Lq2/b;->c:Z

    .line 21
    .line 22
    iget-object v2, p0, Lq2/b;->e:LG2/d$b;

    .line 23
    .line 24
    invoke-direct {v0, p1, v1, v2}, LG2/d;-><init>(LE2/a;ZLG2/d$b;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lq2/b;->d:LG2/d;

    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lq2/b;->b:LE2/a;

    .line 2
    .line 3
    invoke-interface {p0}, LE2/a;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
