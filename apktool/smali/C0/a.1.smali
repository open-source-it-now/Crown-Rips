.class public abstract LC0/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LC0/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC0/a$a;,
        LC0/a$j;,
        LC0/a$i;,
        LC0/a$h;,
        LC0/a$g;,
        LC0/a$f;,
        LC0/a$c;,
        LC0/a$b;,
        LC0/a$e;,
        LC0/a$d;
    }
.end annotation


# static fields
.field private static final c:Ljava/util/Set;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LC0/a;->c:Ljava/util/Set;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC0/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LC0/a;->b:Ljava/lang/String;

    .line 7
    .line 8
    sget-object p1, LC0/a;->c:Ljava/util/Set;

    .line 9
    .line 10
    invoke-interface {p1, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static d()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, LC0/a;->c:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LC0/a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract b()Z
.end method

.method public c()Z
    .locals 1

    .line 1
    sget-object v0, LC0/a$a;->a:Ljava/util/Set;

    .line 2
    .line 3
    iget-object p0, p0, LC0/a;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lyb/a;->b(Ljava/util/Collection;Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public isSupported()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LC0/a;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LC0/a;->c()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method
