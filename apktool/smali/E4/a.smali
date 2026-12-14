.class public final LE4/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE4/a$a;
    }
.end annotation


# static fields
.field private static final e:LE4/a;


# instance fields
.field private final a:LE4/f;

.field private final b:Ljava/util/List;

.field private final c:LE4/b;

.field private final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE4/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE4/a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LE4/a$a;->b()LE4/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LE4/a;->e:LE4/a;

    .line 11
    .line 12
    return-void
.end method

.method constructor <init>(LE4/f;Ljava/util/List;LE4/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE4/a;->a:LE4/f;

    .line 5
    .line 6
    iput-object p2, p0, LE4/a;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LE4/a;->c:LE4/b;

    .line 9
    .line 10
    iput-object p4, p0, LE4/a;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public static e()LE4/a$a;
    .locals 1

    .line 1
    new-instance v0, LE4/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE4/a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LE4/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b()LE4/b;
    .locals 0

    .line 1
    iget-object p0, p0, LE4/a;->c:LE4/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LE4/a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()LE4/f;
    .locals 0

    .line 1
    iget-object p0, p0, LE4/a;->a:LE4/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()[B
    .locals 0

    .line 1
    invoke-static {p0}, LB4/l;->a(Ljava/lang/Object;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
