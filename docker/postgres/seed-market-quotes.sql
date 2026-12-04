--
-- PostgreSQL database dump
--

\restrict 4YFuZ5UrCV59PXe7afZ1PMtRucIZg84bOlcLLaqUdNBtC7t9cqod11qTajlwsKn

-- Dumped from database version 18.7
-- Dumped by pg_dump version 18.7

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Data for Name: market_quotes; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (1, 'INR', 'INE001A01036', '2026-12-04 09:30:00', 'YIELD', 7.100000, 1);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (2, 'INR', 'INE002A01036', '2026-12-04 09:35:00', 'CLEAN_PRICE', 9850.500000, 1);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (3, 'INR', 'INE003A01036', '2026-12-04 10:00:00', 'YIELD', 8.250000, 2);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (4, 'INR', 'INE004A01036', '2026-12-04 10:00:00', 'YIELD', 7.250000, 3);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (5, 'INR', 'INE004A01036', '2026-12-04 10:30:00', 'YIELD', 7.250000, 3);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (6, 'INR', 'INE004A01036', '2026-12-04 10:30:00', 'CLEAN_PRICE', 9850.500000, 3);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (7, 'INR', 'INE004A01036', '2026-12-04 11:00:00', 'YIELD', 7.250000, 3);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (8, 'INR', 'INE004A01036', '2026-12-04 11:30:00', 'YIELD', 7.250000, 3);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (9, 'INR', 'INE004A01036', '2026-12-04 12:00:00', 'YIELD', 7.300000, 3);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (10, 'INR', 'INE004A01036', '2026-12-04 12:00:00', 'CLEAN_PRICE', 9850.500000, 3);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (11, 'INR', 'INE005A01036', '2026-12-04 12:30:00', 'YIELD', 7.500000, 4);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (12, 'INR', 'INE005A01036', '2026-12-04 13:30:00', 'YIELD', 9.000000, 5);
INSERT INTO public.market_quotes (quote_id, currency, isin, observed_at, quote_type, quote_value, snapshot_id) VALUES (13, 'INR', 'INE006A01036', '2026-12-04 13:40:00', 'YIELD', 9.000000, 6);


--
-- Name: market_quotes_quote_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.market_quotes_quote_id_seq', 13, true);


--
-- PostgreSQL database dump complete
--

\unrestrict 4YFuZ5UrCV59PXe7afZ1PMtRucIZg84bOlcLLaqUdNBtC7t9cqod11qTajlwsKn
