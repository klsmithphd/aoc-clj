(ns aoc-clj.year-2026.day01-test
  (:require [clojure.test :refer [deftest testing is]]
            [aoc-clj.util.interface :as u]
            [aoc-clj.year-2026.day01 :as d01]))

(def d01-s01-raw
  ["57"
   "57"
   "55"
   "57"
   "76"
   "78"
   "57"
   "45"
   "43"
   "78"
   "43"
   "76"
   "43"
   "78"
   "57"
   "45"
   "57"
   "76"
   "43"
   "43"
   "76"])

(def d01-s01
  [57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76])

(deftest parse-test
  (testing "Correctly parses the input"
    (is (= d01-s01 (d01/parse d01-s01-raw)))))

(deftest most-frequent-3-ids-test
  (testing "Returns the 3 most frequently occurring ids"
    (is (= [57 43 76] (d01/most-frequent-3-ids d01-s01)))))

(deftest least-frequent-3-ids-test
  (testing "Returns the 3 least frequently occurring ids"
    (is (= [78 45 55] (d01/least-frequent-3-ids d01-s01)))))

(deftest most-frequent-3-id-product-test
  (testing "Returns the product of the 3 most frequently occurring ids"
    (is (= 186276 (d01/product (d01/most-frequent-3-ids d01-s01))))))

(deftest least-frequent-3-id-product-test
  (testing "Returns the product of the 3 least frequently occurring ids"
    (is (= 193050 (d01/product (d01/least-frequent-3-ids d01-s01))))))

(def day01-input (u/parse-puzzle-input d01/parse 2026 1))

(deftest part1-test
  (testing "Reproduces the answer for day01, part1"
    (is (= 369234600 (d01/part1 day01-input)))))

(deftest part2-test
  (testing "Reproduces the answer for day01, part2"
    (is (= 449414595 (d01/part2 day01-input)))))
