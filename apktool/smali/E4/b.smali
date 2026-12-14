.class public final LE4/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE4/b$a;
    }
.end annotation


# static fields
.field private static final b:LE4/b;


# instance fields
.field private final a:LE4/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE4/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE4/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LE4/b$a;->a()LE4/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LE4/b;->b:LE4/b;

    .line 11
    .line 12
    return-void
.end method

.method constructor <init>(LE4/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE4/b;->a:LE4/e;

    .line 5
    .line 6
    return-void
.end method

.method public static b()LE4/b$a;
    .locals 1

    .line 1
    new-instance v0, LE4/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE4/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()LE4/e;
    .locals 0

    .line 1
    iget-object p0, p0, LE4/b;->a:LE4/e;

    .line 2
    .line 3
    return-object p0
.end method
