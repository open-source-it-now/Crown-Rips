.class Lcom/facebook/imagepipeline/producers/A$a;
.super Lcom/facebook/imagepipeline/producers/t;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/imagepipeline/producers/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# instance fields
.field private final c:Lcom/facebook/imagepipeline/producers/b0;

.field private final d:LI1/n;

.field private final e:LK2/k;

.field private final f:LK2/d;

.field private final g:LK2/d;


# direct methods
.method public constructor <init>(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;LI1/n;LK2/k;LK2/d;LK2/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/producers/t;-><init>(Lcom/facebook/imagepipeline/producers/n;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/A$a;->c:Lcom/facebook/imagepipeline/producers/b0;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/facebook/imagepipeline/producers/A$a;->d:LI1/n;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/facebook/imagepipeline/producers/A$a;->e:LK2/k;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/facebook/imagepipeline/producers/A$a;->f:LK2/d;

    .line 11
    .line 12
    iput-object p6, p0, Lcom/facebook/imagepipeline/producers/A$a;->g:LK2/d;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic h(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, LR2/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/A$a;->p(LR2/k;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p(LR2/k;I)V
    .locals 5

    .line 1
    const-string v0, "origin"

    .line 2
    .line 3
    :try_start_0
    invoke-static {}, LY2/b;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const-string v1, "EncodedProbeProducer#onNewResultImpl"

    .line 10
    .line 11
    invoke-static {v1}, LY2/b;->a(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {p2}, Lcom/facebook/imagepipeline/producers/c;->e(I)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_6

    .line 19
    .line 20
    if-eqz p1, :cond_6

    .line 21
    .line 22
    const/16 v1, 0xa

    .line 23
    .line 24
    invoke-static {p2, v1}, Lcom/facebook/imagepipeline/producers/c;->l(II)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_6

    .line 29
    .line 30
    invoke-virtual {p1}, LR2/k;->A()LD2/c;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v2, LD2/c;->d:LD2/c;

    .line 35
    .line 36
    if-ne v1, v2, :cond_1

    .line 37
    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_1
    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/A$a;->c:Lcom/facebook/imagepipeline/producers/b0;

    .line 41
    .line 42
    invoke-interface {v1}, Lcom/facebook/imagepipeline/producers/b0;->h()LX2/b;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object v2, p0, Lcom/facebook/imagepipeline/producers/A$a;->e:LK2/k;

    .line 47
    .line 48
    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/A$a;->c:Lcom/facebook/imagepipeline/producers/b0;

    .line 49
    .line 50
    invoke-interface {v3}, Lcom/facebook/imagepipeline/producers/b0;->c()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-interface {v2, v1, v3}, LK2/k;->a(LX2/b;Ljava/lang/Object;)LB1/d;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/A$a;->f:LK2/d;

    .line 59
    .line 60
    invoke-virtual {v3, v2}, LK2/d;->a(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    const-string v3, "memory_encoded"

    .line 64
    .line 65
    iget-object v4, p0, Lcom/facebook/imagepipeline/producers/A$a;->c:Lcom/facebook/imagepipeline/producers/b0;

    .line 66
    .line 67
    invoke-interface {v4, v0}, Lu2/a;->A(Ljava/lang/String;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_4

    .line 76
    .line 77
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/A$a;->g:LK2/d;

    .line 78
    .line 79
    invoke-virtual {v0, v2}, LK2/d;->b(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_5

    .line 84
    .line 85
    invoke-virtual {v1}, LX2/b;->c()LX2/b$b;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sget-object v1, LX2/b$b;->a:LX2/b$b;

    .line 90
    .line 91
    if-ne v0, v1, :cond_2

    .line 92
    .line 93
    const/4 v0, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_2
    const/4 v0, 0x0

    .line 96
    :goto_0
    iget-object v1, p0, Lcom/facebook/imagepipeline/producers/A$a;->d:LI1/n;

    .line 97
    .line 98
    invoke-interface {v1}, LI1/n;->get()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, LM2/c;

    .line 103
    .line 104
    if-eqz v0, :cond_3

    .line 105
    .line 106
    invoke-interface {v1}, LM2/c;->b()LK2/j;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    goto :goto_1

    .line 111
    :cond_3
    invoke-interface {v1}, LM2/c;->c()LK2/j;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    :goto_1
    invoke-virtual {v0, v2}, LK2/j;->f(LB1/d;)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/A$a;->g:LK2/d;

    .line 119
    .line 120
    invoke-virtual {v0, v2}, LK2/d;->a(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    const-string v1, "disk"

    .line 125
    .line 126
    iget-object v3, p0, Lcom/facebook/imagepipeline/producers/A$a;->c:Lcom/facebook/imagepipeline/producers/b0;

    .line 127
    .line 128
    invoke-interface {v3, v0}, Lu2/a;->A(Ljava/lang/String;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_5

    .line 137
    .line 138
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/A$a;->g:LK2/d;

    .line 139
    .line 140
    invoke-virtual {v0, v2}, LK2/d;->a(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    :cond_5
    :goto_2
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/t;->o()Lcom/facebook/imagepipeline/producers/n;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-interface {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/n;->c(Ljava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 148
    .line 149
    .line 150
    invoke-static {}, LY2/b;->d()Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    if-eqz p0, :cond_7

    .line 155
    .line 156
    invoke-static {}, LY2/b;->b()V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_6
    :goto_3
    :try_start_1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/t;->o()Lcom/facebook/imagepipeline/producers/n;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-interface {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/n;->c(Ljava/lang/Object;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 165
    .line 166
    .line 167
    invoke-static {}, LY2/b;->d()Z

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    if-eqz p0, :cond_7

    .line 172
    .line 173
    invoke-static {}, LY2/b;->b()V

    .line 174
    .line 175
    .line 176
    :cond_7
    return-void

    .line 177
    :catchall_0
    move-exception p0

    .line 178
    invoke-static {}, LY2/b;->d()Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-eqz p1, :cond_8

    .line 183
    .line 184
    invoke-static {}, LY2/b;->b()V

    .line 185
    .line 186
    .line 187
    :cond_8
    throw p0
.end method
