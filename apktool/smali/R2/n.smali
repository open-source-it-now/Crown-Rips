.class public LR2/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LR2/m;


# instance fields
.field private final a:I

.field private final b:I

.field private final c:I

.field private final d:LR2/p;

.field private final e:Ljava/util/Map;


# direct methods
.method public constructor <init>(IIILR2/p;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LR2/n;->a:I

    .line 5
    .line 6
    iput p2, p0, LR2/n;->b:I

    .line 7
    .line 8
    iput p3, p0, LR2/n;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LR2/n;->d:LR2/p;

    .line 11
    .line 12
    iput-object p5, p0, LR2/n;->e:Ljava/util/Map;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public getExtras()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/n;->e:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHeight()I
    .locals 0

    .line 1
    iget p0, p0, LR2/n;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public getWidth()I
    .locals 0

    .line 1
    iget p0, p0, LR2/n;->a:I

    .line 2
    .line 3
    return p0
.end method
