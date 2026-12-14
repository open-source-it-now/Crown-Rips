.class public final Lo4/c;
.super Landroid/text/style/MetricAffectingSpan;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lo4/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo4/c$a;
    }
.end annotation


# static fields
.field public static final f:Lo4/c$a;


# instance fields
.field private final a:I

.field private final b:I

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:Landroid/content/res/AssetManager;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo4/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo4/c$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo4/c;->f:Lo4/c$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V
    .locals 1

    .line 1
    const-string v0, "assetManager"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroid/text/style/MetricAffectingSpan;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lo4/c;->a:I

    .line 10
    .line 11
    iput p2, p0, Lo4/c;->b:I

    .line 12
    .line 13
    iput-object p3, p0, Lo4/c;->c:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p4, p0, Lo4/c;->d:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p5, p0, Lo4/c;->e:Landroid/content/res/AssetManager;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lo4/c;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lo4/c;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget p0, p0, Lo4/c;->a:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    :cond_0
    return p0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget p0, p0, Lo4/c;->b:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p0, v0, :cond_0

    .line 5
    .line 6
    const/16 p0, 0x190

    .line 7
    .line 8
    :cond_0
    return p0
.end method

.method public updateDrawState(Landroid/text/TextPaint;)V
    .locals 8

    .line 1
    const-string v0, "ds"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lo4/c;->f:Lo4/c$a;

    .line 7
    .line 8
    iget v3, p0, Lo4/c;->a:I

    .line 9
    .line 10
    iget v4, p0, Lo4/c;->b:I

    .line 11
    .line 12
    iget-object v5, p0, Lo4/c;->c:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v6, p0, Lo4/c;->d:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v7, p0, Lo4/c;->e:Landroid/content/res/AssetManager;

    .line 17
    .line 18
    move-object v2, p1

    .line 19
    invoke-static/range {v1 .. v7}, Lo4/c$a;->a(Lo4/c$a;Landroid/graphics/Paint;IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public updateMeasureState(Landroid/text/TextPaint;)V
    .locals 8

    .line 1
    const-string v0, "paint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lo4/c;->f:Lo4/c$a;

    .line 7
    .line 8
    iget v3, p0, Lo4/c;->a:I

    .line 9
    .line 10
    iget v4, p0, Lo4/c;->b:I

    .line 11
    .line 12
    iget-object v5, p0, Lo4/c;->c:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v6, p0, Lo4/c;->d:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v7, p0, Lo4/c;->e:Landroid/content/res/AssetManager;

    .line 17
    .line 18
    move-object v2, p1

    .line 19
    invoke-static/range {v1 .. v7}, Lo4/c$a;->a(Lo4/c$a;Landroid/graphics/Paint;IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
