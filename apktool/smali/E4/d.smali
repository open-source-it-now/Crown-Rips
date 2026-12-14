.class public final LE4/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE4/d$a;
    }
.end annotation


# static fields
.field private static final c:LE4/d;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE4/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE4/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LE4/d$a;->a()LE4/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LE4/d;->c:LE4/d;

    .line 11
    .line 12
    return-void
.end method

.method constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE4/d;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LE4/d;->b:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public static c()LE4/d$a;
    .locals 1

    .line 1
    new-instance v0, LE4/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE4/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LE4/d;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LE4/d;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
