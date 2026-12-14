.class final Lk5/C;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lk5/e;


# instance fields
.field private final a:Lk5/C;

.field private final b:Ll5/f;

.field private final c:Ll5/f;

.field private final d:Ll5/f;

.field private final e:Ll5/f;

.field private final f:Ll5/f;

.field private final g:Ll5/f;


# direct methods
.method synthetic constructor <init>(Lk5/n;Lk5/B;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p0, p0, Lk5/C;->a:Lk5/C;

    .line 5
    .line 6
    new-instance p2, Lk5/p;

    .line 7
    .line 8
    invoke-direct {p2, p1}, Lk5/p;-><init>(Lk5/n;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lk5/C;->b:Ll5/f;

    .line 12
    .line 13
    new-instance p1, Lk5/x;

    .line 14
    .line 15
    invoke-direct {p1, p2}, Lk5/x;-><init>(Ll5/f;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Ll5/d;->a(Ll5/f;)Ll5/f;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lk5/C;->c:Ll5/f;

    .line 23
    .line 24
    new-instance v0, Lk5/v;

    .line 25
    .line 26
    invoke-direct {v0, p2, p1}, Lk5/v;-><init>(Ll5/f;Ll5/f;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Ll5/d;->a(Ll5/f;)Ll5/f;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lk5/C;->d:Ll5/f;

    .line 34
    .line 35
    new-instance v0, Lk5/j;

    .line 36
    .line 37
    invoke-direct {v0, p2}, Lk5/j;-><init>(Ll5/f;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Ll5/d;->a(Ll5/f;)Ll5/f;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lk5/C;->e:Ll5/f;

    .line 45
    .line 46
    new-instance v1, Lk5/m;

    .line 47
    .line 48
    invoke-direct {v1, p1, v0, p2}, Lk5/m;-><init>(Ll5/f;Ll5/f;Ll5/f;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v1}, Ll5/d;->a(Ll5/f;)Ll5/f;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lk5/C;->f:Ll5/f;

    .line 56
    .line 57
    new-instance p2, Lk5/o;

    .line 58
    .line 59
    invoke-direct {p2, p1}, Lk5/o;-><init>(Ll5/f;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p2}, Ll5/d;->a(Ll5/f;)Ll5/f;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p0, Lk5/C;->g:Ll5/f;

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final zza()Lk5/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lk5/C;->g:Ll5/f;

    .line 2
    .line 3
    invoke-interface {p0}, Ll5/f;->zza()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lk5/b;

    .line 8
    .line 9
    return-object p0
.end method
