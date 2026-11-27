(ns twelve-days-improved
  (:require [clojure.pprint :refer [cl-format]]
            [clojure.string :as s]))


(def lines
  (let [parts ["twelve Drummers Drumming" "eleven Pipers Piping" "ten Lords-a-Leaping"
               "nine Ladies Dancing" "eight Maids-a-Milking" "seven Swans-a-Swimming"
               "six Geese-a-Laying" "five Gold Rings" "four Calling Birds"
               "three French Hens" "two Turtle Doves" "a Partridge"]]
    (mapv #(cl-format nil "On the ~:r day of Christmas my true love ~
                           gave to me: ~{~a~#[~;X and ~:;, ~]~} in a Pear Tree."
                      % (take-last % parts))
          (range 1 13))))

(defn recite [start end]
  (s/join \newline (subvec lines (dec start) end)))