.class public final LE4/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE4/e$a;
    }
.end annotation


# static fields
.field private static final c:LE4/e;


# instance fields
.field private final a:J

.field private final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE4/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE4/e$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LE4/e$a;->a()LE4/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LE4/e;->c:LE4/e;

    .line 11
    .line 12
    return-void
.end method

.method constructor <init>(JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LE4/e;->a:J

    .line 5
    .line 6
    iput-wide p3, p0, LE4/e;->b:J

    .line 7
    .line 8
    return-void
.end method

.method public static c()LE4/e$a;
    .locals 1

    .line 1
    new-instance v0, LE4/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE4/e$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LE4/e;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public b()J
    .locals 2

    .line 1
    iget-wide v0, p0, LE4/e;->b:J

    .line 2
    .line 3
    return-wide v0
.end method
