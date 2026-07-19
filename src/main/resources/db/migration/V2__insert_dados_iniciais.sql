INSERT INTO modalidades (nome)
VALUES ('Jiu-Jitsu'),
       ('Muay Thai'),
       ('Boxe');


INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Mensal', id, 150.00
FROM modalidades WHERE nome = 'Jiu-Jitsu';

INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Trimestral', id, 400.00
FROM modalidades WHERE nome = 'Jiu-Jitsu';

INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Anual', id, 1400.00
FROM modalidades WHERE nome = 'Jiu-Jitsu';

INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Mensal', id, 120.00
FROM modalidades WHERE nome = 'Muay Thai';

INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Trimestral', id, 350.00
FROM modalidades WHERE nome = 'Muay Thai';

INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Anual', id, 1200.00
FROM modalidades WHERE nome = 'Muay Thai';

INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Mensal', id, 100.00
FROM modalidades WHERE nome = 'Boxe';

INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Trimestral', id, 300.00
FROM modalidades WHERE nome = 'Boxe';

INSERT INTO planos(nome, modalidade_id, valor)
SELECT 'Plano Anual', id, 1000.00
FROM modalidades WHERE nome = 'Boxe';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Branca', id
FROM modalidades WHERE nome = 'Jiu-Jitsu';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Azul', id
FROM modalidades WHERE nome = 'Jiu-Jitsu';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Roxa', id
FROM modalidades WHERE nome = 'Jiu-Jitsu';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Marrom', id
FROM modalidades WHERE nome = 'Jiu-Jitsu';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Preta', id
FROM modalidades WHERE nome = 'Jiu-Jitsu';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Branca', id
FROM modalidades WHERE nome = 'Muay Thai';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Azul', id
FROM modalidades WHERE nome = 'Muay Thai';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Roxa', id
FROM modalidades WHERE nome = 'Muay Thai';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Marrom', id
FROM modalidades WHERE nome = 'Muay Thai';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Preta', id
FROM modalidades WHERE nome = 'Muay Thai';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Branca', id
FROM modalidades WHERE nome = 'Boxe';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Azul', id
FROM modalidades WHERE nome = 'Boxe';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Roxa', id
FROM modalidades WHERE nome = 'Boxe';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Marrom', id
FROM modalidades WHERE nome = 'Boxe';

INSERT INTO graduacoes(nome, modalidade_id)
SELECT 'Faixa Preta', id
FROM modalidades WHERE nome = 'Boxe';

